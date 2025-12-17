package com.example.myapplication.ui.mypage

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.ZoneId
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.SettingButton
import androidx.compose.foundation.Image
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import com.example.myapplication.R

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MyPage(userId: String)
{
    val today = LocalDate.now(ZoneId.of("Asia/Seoul"))
    val dateText = "${today.year}년 ${today.monthValue}월 ${today.dayOfMonth}일"
    Column(modifier = Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp))
    {
        Text(text = "PlanLink")
        Text(text = "${userId}님, 안녕하세요!\n오늘은 $dateText 입니다.")
        Image(
            painter = painterResource(id = R.drawable.mypageimage),
            contentDescription = "유저 프로필",
            modifier = Modifier.size(300.dp).align(Alignment.CenterHorizontally))
        SettingButton(title = "오늘 일정 확인")
        SettingButton(title = "캘린더 확인")
        SettingButton(title = "1:1 약속 생성")
        SettingButton(title = "단체 약속 생성")
        SettingButton(title = "중복 일정 확인")
        SettingButton(title = "알림 설정")
        SettingButton(title = "로그 아웃")
    }
}

