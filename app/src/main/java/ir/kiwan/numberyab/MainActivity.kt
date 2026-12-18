package ir.kiwan.numberyab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NumberYabApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NumberYabApp() {
    var tab by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("همه شهرها") }
    var message by remember { mutableStateOf("برای شروع، نام کسب‌وکار یا شهر را وارد کنید.") }

    MaterialTheme(colorScheme = lightColorScheme(primary = androidx.compose.ui.graphics.Color(0xFF1456A0))) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("شماره‌یاب کیوان", fontWeight = FontWeight.Bold)
                            Text("جست‌وجوی اطلاعات تماس عمومی ایران", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.Search, null) }, label = { Text("جست‌وجو") })
                    NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.WorkspacePremium, null) }, label = { Text("اشتراک") })
                    NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.AdminPanelSettings, null) }, label = { Text("پنل مالک") })
                }
            }
        ) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when (tab) {
                    0 -> {
                        Card {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text("جست‌وجوی شماره‌های عمومی", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text("فقط اطلاعات تماس کسب‌وکارها و شماره‌هایی که به‌صورت عمومی منتشر شده‌اند.")
                                OutlinedTextField(
                                    value = query, onValueChange = { query = it },
                                    modifier = Modifier.fillMaxWidth(),
                                    label = { Text("نام شغل، فروشگاه یا عبارت جست‌وجو") },
                                    leadingIcon = { Icon(Icons.Default.Search, null) },
                                    singleLine = true
                                )
                                OutlinedTextField(
                                    value = city, onValueChange = { city = it },
                                    modifier = Modifier.fillMaxWidth(),
                                    label = { Text("شهر (مثلاً تهران)") },
                                    singleLine = true
                                )
                                Button(onClick = {
                                    message = if (query.isBlank()) "لطفاً عبارت جست‌وجو را وارد کنید."
                                    else "صفحه آماده است؛ اتصال به منبع جست‌وجوی عمومی و سرور هنوز باید راه‌اندازی شود."
                                }, modifier = Modifier.fillMaxWidth()) { Text("جست‌وجو") }
                                Text(message, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                        Card {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("سهمیه رایگان", fontWeight = FontWeight.Bold)
                                Text("نسخه نمایشی: ۱۰ جست‌وجو در روز (سهمیه واقعی پس از اتصال سرور اعمال می‌شود).")
                            }
                        }
                    }
                    1 -> {
                        Text("طرح‌های اشتراک", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        PlanCard("رایگان", "جست‌وجوی محدود و مشاهده اطلاعات عمومی")
                        PlanCard("ویژه ماهانه", "جست‌وجوی بیشتر، فیلترهای پیشرفته و خروجی Excel")
                        PlanCard("ویژه سالانه", "دسترسی ویژه برای یک سال")
                        Text("درگاه پرداخت و فعال‌سازی خودکار اشتراک در مرحله اتصال سرور و درگاه پرداخت پیاده‌سازی می‌شود.")
                    }
                    else -> {
                        Card {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("پنل مالک", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text("این بخش فعلاً طرح اولیه رابط مدیریتی است. دسترسی مالک باید با ورود امن و نقش مالک در سرور تأیید شود؛ مخفی‌کردن دکمه به‌تنهایی امنیت ایجاد نمی‌کند.")
                                OwnerItem("مدیریت کاربران")
                                OwnerItem("فعال‌سازی یا تعلیق اشتراک")
                                OwnerItem("تغییر سهمیه کاربران رایگان")
                                OwnerItem("مدیریت طرح‌ها و تعرفه‌ها")
                                OwnerItem("گزارش فروش و پرداخت‌ها")
                                OwnerItem("مدیریت مدیران فرعی")
                            }
                        }
                    }
                }
                Text("نسخه ۰.۱.۰ • نمونه اولیه", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun PlanCard(title: String, description: String) {
    Card {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Stars, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(description, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun OwnerItem(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.CheckCircleOutline, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.width(8.dp))
        Text(text)
    }
}
