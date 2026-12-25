package com.example.zachet

import android.content.Intent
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.zachet.back.task
import com.example.zachet.back.taskObject
import com.example.zachet.ui.theme.ZachetTheme

class AdminActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ZachetTheme {
                Greeting(onBack = {finish()})
            }
        }
    }
}


@Composable
fun Greeting(onBack:()-> Unit) {
    val name = rememberTextFieldState()
    val name_prd = rememberTextFieldState()
    val description = rememberTextFieldState()
    val srok = rememberTextFieldState()
    val context = LocalContext.current
    var enabledButton by remember{ mutableStateOf(false) }
    if(name.text.isEmpty() and name_prd.text.isEmpty() and description.text.isEmpty() and srok.text.isEmpty()){
        enabledButton=false
    }else{
        enabledButton=true
    }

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
                    text = "Создать предмet",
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
                    TextField(
                        state = name,
                        label ={Text("Name", color = Color.White)},
                        shape =  RoundedCornerShape(20.dp),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color(0XFF44444E),
                            )
                    )
                    HorizontalDivider(color = Color(0xFF2C2C32))
                    TextField(
                        state = name_prd,
                        label ={Text("Name predmet", color = Color.White)},
                        shape =  RoundedCornerShape(20.dp),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color(0XFF44444E),
                        )
                    )
                    HorizontalDivider(color = Color(0xFF2C2C32))
                    TextField(
                        state = description,
                        label ={Text("description", color = Color.White)},
                        shape =  RoundedCornerShape(20.dp),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color(0XFF44444E),
                        )
                    )
                    HorizontalDivider(color = Color(0xFF2C2C32))
                    TextField(
                        state = srok,
                        label ={Text("deadline", color = Color.White)},
                        shape =  RoundedCornerShape(20.dp),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color(0XFF44444E),
                        )
                    )
                    HorizontalDivider(color = Color(0xFF2C2C32))
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        enabled = enabledButton,
                        onClick = {
                            var idstart = taskObject.tasks.size
                            val acc= task(
                                id = idstart++,
                                image = R.drawable.book_2_24px,
                                name = name.text.toString(),
                                name_Prd = name_prd.text.toString(),
                                description = description.text.toString(),
                                srok = srok.text.toString(),
                                confirm = false
                            )

                            val intent= Intent(
                                context, MainActivity::class.java
                            )
                            taskObject.taskAdd(acc)
                            context.startActivity(intent)
                        },
                    ){
                        Text("Создать")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    ZachetTheme {
        Greeting({})
    }
}