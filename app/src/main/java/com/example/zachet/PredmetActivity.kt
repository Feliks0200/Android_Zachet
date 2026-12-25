package com.example.zachet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.zachet.back.task
import com.example.zachet.back.taskObject
import com.example.zachet.ui.theme.ZachetTheme

class PredmetActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val id=intent.getIntExtra("id",0)
        val image=intent.getIntExtra("image",R.drawable.book_2_24px)
        val name=intent.getStringExtra("name")?:""
        val name_prd=intent.getStringExtra("name_prd")?:""
        val description=intent.getStringExtra("description")?:""
        val srok=intent.getStringExtra("srok")?:""
        val confirm=intent.getBooleanExtra("confirm",false)
        setContent {
            PredmetScreen(id,image,name,name_prd,description,srok,confirm,onBack = {
                finish()
            })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    ZachetTheme {
        PredmetScreen(1,R.drawable.book_2_24px,"aboba","math","description","1111aa",false,{})
    }
}


@Composable
fun PredmetScreen(
    id: Int,
    image:Int,
    name: String,
    name_prd: String,
    description: String,
    srok: String,
    confirm: Boolean,
    onBack: () -> Unit
) {

    val Tasks = task(id, image,name,name_prd,description,srok,confirm)
    val prior = taskObject.getPrioir(Tasks.id)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFF121215)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        painter = painterResource(R.drawable.arrow_left_24px),
                        contentDescription = "Назад",
                        tint = Color(0xFFF2F2F2)
                    )
                }
                Text(
                    text = "Предмет",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFF2F2F2)
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1E22)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Image(
                        painter = painterResource(Tasks.image),
                        contentDescription =  Tasks.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(12.dp, RoundedCornerShape(12.dp))
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop,
                    )

                    Text(
                        text = name,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF2F2F2)
                    )

                    Text(
                        text = Tasks.name_Prd,
                        fontSize = 15.sp,
                        color = Color(0xFFA0A0A8)
                    )


                    HorizontalDivider(color = Color(0xFF2C2C32))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = Tasks.description,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFF2F2F2)
                        )
                    }

                    HorizontalDivider(color = Color(0xFF2C2C32))
                    Button(
                        onClick = { taskObject.increase(Tasks.id)},
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Повысить важность")
                    }
                    Text("Важность : ${prior}", color = Color.White)
                    HorizontalDivider(color = Color(0xFF2C2C32))
                    Button(
                        onClick = { taskObject.confirmedPP(Tasks)},
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Я сделал")
                    }
                }
            }
        }
    }
}