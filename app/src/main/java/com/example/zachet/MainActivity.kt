package com.example.zachet

import android.R.attr.icon
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.zachet.back.task
import com.example.zachet.back.taskObject
import com.example.zachet.ui.theme.ZachetTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ZachetTheme(darkTheme = true) {
                GreetingPreview()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ZachetTheme(darkTheme = true) {
        MainScreen()
    }
}

@Composable
fun MainScreen() {
    val context = LocalContext.current
    val tasks = taskObject.tasks
    var testing by remember { mutableStateOf(false) }
    var filterState by remember { mutableStateOf<Boolean?>(null) }

    if (taskObject.tasks.isEmpty()) {
        for (i in 0..14) {
            taskObject.taskAdd(
                task(
                    i,
                    R.drawable.book_2_24px,
                    "delenie$i",
                    "math$i",
                    "math sciense very large description because i don't know english bukovki xdxd$i",
                    "do ${i * i} veka",
                    false
                )
            )
        }
    }

    val filteredTasks = when (filterState) {
        null -> tasks
        true -> tasks.filter { it.confirm == true }
        false -> tasks.filter { it.confirm == false }
    }

    if (tasks.isEmpty()) {
        testing = true
    } else {
        testing = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 36.dp, start = 16.dp, end = 16.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { filterState = null },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (filterState == null) Color(0xFF497551) else Color(0xFF242428)
                )
            ) {
                Text("Все")
            }
            Button(
                onClick = { filterState = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (filterState == true) Color(0xFF497551) else Color(0xFF242428)
                )
            ) {
                Text("Сделанные")
            }
            Button(
                onClick = { filterState = false },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (filterState == false) Color(0xFF497551) else Color(0xFF242428)
                )
            ) {
                Text("Не сделанные")
            }
        }

        if (testing || filteredTasks.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF121212))
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.filter_none_24px),
                        contentDescription = "задач нету",
                        modifier = Modifier.size(100.dp),
                        tint = Color(0xFF9E9EA6)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Пока задач нету",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = Color(0xFFFFFFFF),
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF121212)),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredTasks, key = { it.id }) { t ->
                    Tasks(t)
                }
            }
        }
    }

    Button(onClick = {
        val intent = Intent(context, AdminActivity::class.java)
        context.startActivity(intent)
    }) {
        Text("admin")
    }
}

@Composable
fun Tasks_check(t: task, confirmed: Boolean) {
    val context = LocalContext.current
    if (t.confirm == confirmed) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = setColor(t.id)
            ),
            onClick = {
                val intent = Intent(context, PredmetActivity::class.java).apply {
                    putExtra("id", t.id)
                    putExtra("image", t.image)
                    putExtra("name", t.name)
                    putExtra("name_prd", t.name_Prd)
                    putExtra("description", t.description)
                    putExtra("srok", t.srok)
                    putExtra("confirm", t.confirm)
                }
                context.startActivity(intent)
            }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Image(
                    painter = painterResource(t.image),
                    contentDescription = t.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(12.dp, RoundedCornerShape(12.dp))
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = t.name,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFF5F5F5)
                )
                Text(
                    text = t.description,
                    color = Color(0xFFB3B3B8)
                )
            }
        }
    }
}

@Composable
fun setColor(id: Int): Color {
    if (taskObject.getChel(id).confirm == true) {
        return Color(0xFF497551)
    }
    if (taskObject.getPrioir(id) >= 5) {
        return Color(0xFF754949)
    } else {
        return Color(0xFF242428)
    }
}

@Composable
fun Tasks(t: task) {
    val context = LocalContext.current

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = setColor(t.id)
        ),
        onClick = {
            val intent = Intent(context, PredmetActivity::class.java).apply {
                putExtra("id", t.id)
                putExtra("image", t.image)
                putExtra("name", t.name)
                putExtra("name_prd", t.name_Prd)
                putExtra("description", t.description)
                putExtra("srok", t.srok)
                putExtra("confirm", t.confirm)
            }
            context.startActivity(intent)
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(t.image),
                contentDescription = t.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(12.dp, RoundedCornerShape(12.dp))
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = t.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFF5F5F5)
            )
            Text(
                text = t.description,
                color = Color(0xFFB3B3B8)
            )
        }
    }
}