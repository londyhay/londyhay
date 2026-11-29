package com.example.selfintroductionapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.selfintroductionapp.ui.theme.SelfIntroductionAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SelfIntroductionAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StandbyScreen(
                        name = USER_NAME,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun StandbyScreen(
    name: String,
    modifier: Modifier = Modifier,
    initialShowScreen: Boolean = false,
) {
    var showScreen by remember {
        mutableStateOf(initialShowScreen)
    }
    var donateScreen by remember {
        mutableStateOf(false)
    }
    if (donateScreen) {
        DonateScreen(
            onMainClick = {
                donateScreen = false
            }
        )
    } else   if (showScreen) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.introduceackground),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop // 違和感なく画像を引き伸ばす
            )
            Column(modifier = Modifier) {
                Spacer(modifier = Modifier.height(15.dp))
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 30.dp),
                    text = "名前: $name"
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    modifier = Modifier.padding(start = 30.dp),
                    text = "学年: $grade"
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    modifier = Modifier.padding(start = 30.dp),
                    text = "趣味: $hobby"
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    modifier = Modifier.padding(start = 30.dp),
                    text = "好きなこと: $favorite"
                )
                Spacer(modifier = Modifier.height(30.dp))
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "出来ること,実績など",
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    modifier = Modifier.padding(start = 30.dp),
                    text = profile
                )
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.weight(30f))
                Button(
                    onClick = {
                        showScreen = false
                    }
                ) {
                    Text(
                        text = "戻る"
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
            }
        }
    } else {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop // 違和感なく画像を引き伸ばす
            )
            Text(
                text = "version: ${BuildConfig.VERSION_NAME}"
            )
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.iroha), // 表示する画像
                    contentDescription = "プロフィール画像", // 画像の説明
                    modifier = Modifier
                        .size(300.dp)
                        .clip(CircleShape)
                )
                Text(
                    text = name,
                    fontSize = 50.sp,
                    color = Color(0xFFFFB74D),
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "自己紹介",
                    fontSize = 33.sp,
                    color = Color(0xFFFFB74D)
                )
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.End
            ) {
                Spacer(modifier = Modifier.weight(40f))
                Button(
                    onClick = {
                        donateScreen = true
                    },
                    modifier = Modifier.defaultMinSize(minWidth = 1.dp, minHeight = 1.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "支援",
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.weight(30f))
                Button(
                    onClick = {
                        showScreen = true
                    }
                ) {
                    Text(
                        text = "進む",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
)
@Composable
fun GreetingPreview() {
    SelfIntroductionAppTheme {
        StandbyScreen(USER_NAME,
            initialShowScreen = false
        )
    }
}

