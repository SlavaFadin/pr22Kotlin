package com.example.pr22kotlin

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class pr14Compose : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainSecondScreen()
        }
    }
}

@Composable
fun MainSecondScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "1. Элементы в углах экрана",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .background(Color(0xFFEEEEEE))
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .size(80.dp)
                            .background(Color.Red, RoundedCornerShape(8.dp))
                            .border(2.dp, Color.Black, RoundedCornerShape(8.dp))
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "Top Start",
                            color = Color.White,
                            fontSize = 12.sp,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .size(80.dp)
                            .background(Color.Blue, CircleShape)
                            .border(2.dp, Color.Yellow, CircleShape)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "Top End",
                            color = Color.White,
                            fontSize = 12.sp,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .size(80.dp)
                            .background(Color.Green, CutCornerShape(16.dp))
                            .border(2.dp, Color.Magenta, CutCornerShape(16.dp))
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "Bottom Start",
                            color = Color.White,
                            fontSize = 12.sp,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(80.dp)
                            .background(Color(0xFFFFA500), RoundedCornerShape(50))
                            .border(2.dp, Color.Cyan, RoundedCornerShape(50))
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "Bottom End",
                            color = Color.White,
                            fontSize = 12.sp,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "2. Элементы по центру сторон",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .background(Color(0xFFEEEEEE))
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .size(70.dp)
                            .background(Color(0xFF9C27B0))
                            .border(BorderStroke(3.dp, Color.Black))
                            .padding(4.dp)
                    ) {
                        Text(
                            text = "Top Center",
                            color = Color.White,
                            fontSize = 10.sp,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .size(70.dp)
                            .background(Color(0xFF2196F3))
                            .border(BorderStroke(3.dp, Color.White))
                            .padding(4.dp)
                    ) {
                        Text(
                            text = "Center End",
                            color = Color.White,
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .size(70.dp)
                            .background(Color(0xFF4CAF50))
                            .border(BorderStroke(3.dp, Color.Red))
                            .padding(4.dp)
                    ) {
                        Text(
                            text = "Bottom Center",
                            color = Color.White,
                            fontSize = 10.sp,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .size(70.dp)
                            .background(Color(0xFFFFC107))
                            .border(BorderStroke(3.dp, Color.Blue))
                            .padding(4.dp)
                    ) {
                        Text(
                            text = "Center Start",
                            color = Color.Black,
                            fontSize = 10.sp,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "3-4. Границы и отступы",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color(0xFFFFEB3B))
                            .border(4.dp, Color.Red, RoundedCornerShape(12.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "Внутренние отступы",
                            color = Color.Black,
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color(0xFFE91E63))
                            .border(2.dp, Color.Green, CircleShape)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "Круглая граница",
                            color = Color.White,
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color(0xFF3F51B5))
                            .border(3.dp, Color.Yellow, CutCornerShape(16.dp))
                            .padding(10.dp)
                    ) {
                        Text(
                            text = "Срезанные углы",
                            color = Color.White,
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color(0xFF009688))
                            .border(1.dp, Color.Black, RoundedCornerShape(4.dp))
                            .padding(6.dp)
                    ) {
                        Text(
                            text = "Тонкая граница",
                            color = Color.White,
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "5. Start/End vs Left/Right",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .background(Color(0xFFBBDEFB))
                        .padding(start = 16.dp, end = 8.dp)
                ) {
                    Text(
                        text = "Start/End padding (адаптивный)",
                        color = Color.Black,
                        modifier = Modifier.align(Alignment.CenterStart)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .background(Color(0xFF90CAF9))
                        .padding(16.dp, 8.dp)
                ) {
                    Text(
                        text = "Left/Right padding (фиксированный)",
                        color = Color.Black,
                        modifier = Modifier.align(Alignment.CenterStart)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Start/End адаптируются под RTL языки, Left/Right всегда фиксированы",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E8)),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "6. Единицы измерения",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color.Red)
                            .padding(4.dp)
                    ) {
                        Text("50dp", color = Color.White, fontSize = 8.sp)
                    }

                    Column {
                        Text(
                            text = "Текст 12sp",
                            fontSize = 12.sp,
                            color = Color.Black
                        )
                        Text(
                            text = "Текст 16sp",
                            fontSize = 16.sp,
                            color = Color.Black
                        )
                        Text(
                            text = "Текст 20sp",
                            fontSize = 20.sp,
                            color = Color.Black
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color.Blue)
                            .padding(4.dp)
                    ) {
                        Text("Размер", color = Color.White, fontSize = 8.sp)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "В Compose основные единицы: dp (для размеров) и sp (для текста)",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "7. Модификаторы текста",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Обычный текст",
                        color = Color.Black
                    )

                    Text(
                        text = "Подчеркнутый текст",
                        color = Color.Black,
                        textDecoration = TextDecoration.Underline
                    )

                    Text(
                        text = "Зачеркнутый текст",
                        color = Color.Black,
                        textDecoration = TextDecoration.LineThrough
                    )

                    Text(
                        text = "Курсивный текст",
                        color = Color.Black,
                        fontStyle = FontStyle.Italic
                    )

                    Text(
                        text = "Жирный текст",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        buildAnnotatedString {
                            append("Разные ")

                            withStyle(style = SpanStyle(color = Color.Red)) {
                                append("цвета")
                            }

                            append(" и ")

                            withStyle(style = SpanStyle(
                                fontWeight = FontWeight.Bold,
                                background = Color.Yellow
                            )) {
                                append("стили")
                            }

                            append(" в одном тексте")
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5)),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "8-10. Цвета, шрифты и позиционирование",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color(0xFFFF5722))
                    ) {
                        Text(
                            text = "Красный фон",
                            color = Color.White,
                            fontSize = 10.sp,
                            modifier = Modifier.align(Alignment.Center),
                            textAlign = TextAlign.Center
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .background(Color(0xFF673AB7))
                    ) {
                        Text(
                            text = "Фиолетовый фон",
                            color = Color.Yellow,
                            fontSize = 10.sp,
                            modifier = Modifier.align(Alignment.Center),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Разные шрифты:",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Monospace",
                            fontFamily = FontFamily.Monospace,
                            color = Color(0xFFD32F2F),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Cursive",
                            fontFamily = FontFamily.Cursive,
                            color = Color(0xFF7B1FA2),
                            fontSize = 14.sp
                        )
                    }

                    Column {
                        Text(
                            text = "Serif",
                            fontFamily = FontFamily.Serif,
                            color = Color(0xFF1976D2),
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Sans Serif",
                            fontFamily = FontFamily.SansSerif,
                            color = Color(0xFF388E3C),
                            fontSize = 14.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Позиционирование в Box:",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(Color(0xFFE1BEE7))
                        .padding(4.dp)
                ) {
                    Text(
                        text = "TopStart",
                        color = Color.Black,
                        fontSize = 12.sp,
                        modifier = Modifier.align(Alignment.TopStart)
                    )

                    Text(
                        text = "TopEnd",
                        color = Color.Black,
                        fontSize = 12.sp,
                        modifier = Modifier.align(Alignment.TopEnd)
                    )

                    Text(
                        text = "Center",
                        color = Color.Black,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.Center)
                    )

                    Text(
                        text = "BottomStart",
                        color = Color.Black,
                        fontSize = 12.sp,
                        modifier = Modifier.align(Alignment.BottomStart)
                    )

                    Text(
                        text = "BottomEnd",
                        color = Color.Black,
                        fontSize = 12.sp,
                        modifier = Modifier.align(Alignment.BottomEnd)
                    )
                }
            }
        }
    }
}