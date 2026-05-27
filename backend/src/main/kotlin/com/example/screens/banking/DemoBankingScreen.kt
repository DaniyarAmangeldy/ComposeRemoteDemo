package com.example.screens.banking

import androidx.compose.remote.creation.compose.action.Action
import androidx.compose.remote.creation.compose.capture.LocalRemoteComposeCreationState
import androidx.compose.remote.creation.compose.layout.RemoteRowScope
import androidx.compose.remote.creation.compose.modifier.background
import androidx.compose.remote.creation.compose.modifier.border
import androidx.compose.remote.creation.compose.modifier.clip
import androidx.compose.remote.creation.compose.modifier.fillMaxSize
import androidx.compose.remote.creation.compose.modifier.fillMaxWidth
import androidx.compose.remote.creation.compose.modifier.height
import androidx.compose.remote.creation.compose.modifier.offset
import androidx.compose.remote.creation.compose.modifier.padding
import androidx.compose.remote.creation.compose.modifier.size
import androidx.compose.remote.creation.compose.modifier.width
import androidx.compose.remote.creation.compose.shapes.RemoteRoundedCornerShape
import androidx.compose.remote.creation.compose.state.rc
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.screens.Alignment
import com.example.screens.Arrangement
import com.example.screens.Box
import com.example.screens.Column
import com.example.screens.HostAction
import com.example.screens.Image
import com.example.screens.Modifier
import com.example.screens.RemoteBitmapFromId
import com.example.screens.Row
import com.example.screens.Spacer
import com.example.screens.Text
import com.example.screens.captureRemoteDocument
import com.example.screens.dp
import com.example.screens.horizontalScroll
import com.example.screens.onClick
import com.example.screens.sp
import com.example.screens.verticalScroll

class DemoBankingScreen(private val density: Float) {

    companion object {
        val COLOR_BACKGROUND = Color(0xFF131313)
        val COLOR_CARD_BACKGROUND = Color(0xFF1C1C1E)
        val COLOR_ITEM_HIGHLIGHT = Color(0xFF2C2C2E)
        val COLOR_OVERLAY_DARK = Color(0x7F000000)

        val COLOR_BRAND_BLUE = Color(0xFF1493FF)
        val COLOR_BRAND_BLUE_BG_10 = Color(0x261493FF)
        val COLOR_BRAND_BLUE_BG_15 = Color(0x331493FF)
        val COLOR_BRAND_BLUE_BORDER_30 = Color(0x4D1493FF)
        
        val COLOR_BRAND_GREEN = Color(0xFF3FE56C)
        val COLOR_BRAND_GREEN_TEXT = Color(0xFF003912)

        val COLOR_BORDER_WHITE_5 = Color(0x0DFFFFFF)
        val COLOR_BORDER_MUTED = Color(0x33869583)

        val COLOR_TEXT_WHITE = Color(0xFFFFFFFF)
        val COLOR_TEXT_SECONDARY = Color(0xFFBBCBB8)
        val COLOR_TEXT_MUTED = Color(0xFFE5E2E1)
    }

    suspend fun build(widthDp: Int, heightDp: Int): ByteArray {
        return captureRemoteDocument(widthDp, heightDp, density) {
            val creationState = LocalRemoteComposeCreationState.current
            val writer = creationState.document

            // Register Images
            val promo1 = remember { writer.addBitmapUrl("https://lh3.googleusercontent.com/aida-public/AB6AXuB4d6KNr10vKCktHUSBPhf9xXwemSnQEXbslVzdUNtKEBdd_gHZcCM9jRsKezRtpddC9zt8r_MWoB6A4kVc9jH_ujC-QC1EQqnxocrNhuZLes51SBnhbifLyJ-jyti_7amvmaTvCx2aGtOVCN6HebKFh_zhAIn4Et391z4NrSuA-7TIHBSFq0_iXWb-fsIi2YzlKBq2TDkKQvND3WtNBxOk5cYdeEpnTPXpHYpiJCf1UHylr2uhVO-8kz3QGCSF0jpoRjCz4Po-k-xj", 512, 512) }
            val promo2 = remember { writer.addBitmapUrl("https://lh3.googleusercontent.com/aida-public/AB6AXuBSF4S02jlDTMr-L7K54d07a9ACtWZrYgLsK2VhF2z6EbfaQ97f-GUgC_TRWPxIWxnf0rfJsFV4vit3D31hqwv12r_6p2LlXrDUY2skuf7XFD1zjjYQ0KDz-R-aW1EinuBimsPdPO1VQ9D9MuOLWKWw-oaF2P92jxST960E-ugdP-WrLiGvcSEWPQLlUQ3443ZaDYElC5eC-eDCCZISyxw8zRSYnXj6U0PULG-rhRxCIhLi64b4m9uslZTB57QweEL4bg7tDUKhumMg", 512, 293) }
            val promo3 = remember { writer.addBitmapUrl("https://lh3.googleusercontent.com/aida-public/AB6AXuA5YqZcPMuOYvvWKbWczIX6XhJt2QEhr50quFxem3SRokq4x_VaSHUhsOF3kf2vgAOiTsZMtZk39RolpZUl8EFVZLeitP4aQ4rikfq-eusbONvzvadh9XPtyc7auaMGixtR0coXwjN077CEXAy6vP0nx_dWn8-We0K6_WJfkXJChLoMKzSUjpimD9IvXoGW1eSIcz5ei2A6TIvDPkp6Mm8qI3h_siPmbwMz0RjncZ3RSoRhhJM6CPVF-WckrrGg22W1GGPU568gJXz6", 512, 293) }
            
            val feed1 = remember { writer.addBitmapUrl("https://lh3.googleusercontent.com/aida-public/AB6AXuBHi0k8kjrf8pSt-AKYkyeI-pLN1lNW3P57_rJeutNf8TVeXymTQNZfEwBV0m-Xl1qCcrtr2ahwb7WhhfXsxpacgpVfuD1e3WQumVQmxe9ZaEsKQjpTeVpMg5lU9eB1twofIzHGpaW8YZhtn4gHB63i__1G5nNyyS09wJkCpW43VpyLTKZrK0Is7nj5itAwljDM5zn5Wj8yqVLSNcN_8TuLUTHPSVRLsDSly11T3qi5r85TVY8fpE1TYjZu8a1LGlQQ6jQPQQ2b-P2o", 512, 512) }
            val feed2 = remember { writer.addBitmapUrl("https://lh3.googleusercontent.com/aida-public/AB6AXuBH_doOnUS_N3VcqK8PTmpx9bhRYnyECq62m1gYg_VuR2rztWlie1kuTgSHmWG0XMmjae96ZM9BhY5HCL9Z-A1BBTO-cHmWt1m9NMjrSNqHi3e19hOD5n6Gc80xdQrm1rSE0-kzRq3hPh_Y0zqHmpPEKUhvCw_Du9SegO4OzwdPwisxt0sDe6oXmNx879q_WyK90MdOfwnEWvaaV_HiZNkf6zjXfCWyJ8z0HQN4o2vQk5tSYeZxqfNHuFg0aGByjKZA0o0VE_OD0e3s", 512, 512) }

            val servicesIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/services.png", 128, 128) }
            val afishaIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/afisha.png", 128, 128) }
            val aviaIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/avia.png", 128, 128) }
            val productsIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/products.png", 128, 128) }

            val qrIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/qr.png", 128, 128) }
            val phoneIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/phone.png", 128, 128) }
            val addCardIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/add_card.png", 128, 128) }
            val refreshIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/refresh.png", 128, 128) }
            val walletIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/wallet.png", 128, 128) }
            val chevronRightIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/chevron_right.png", 48, 48) }
            val notificationIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/notification.png", 48, 48) }
            val shieldIcon = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/shield.png", 48, 48) }
            val avatarImage = remember { writer.addBitmapUrl("http://10.0.2.2:8080/static/avatar_cartoon.png", 1024, 1024) }

            Column(Modifier.fillMaxSize().background(COLOR_BACKGROUND.rc).verticalScroll()) {
                // 1. Header component
                HeaderWidget(avatarImage, chevronRightIcon, shieldIcon, notificationIcon)
                
                Spacer(Modifier.height(24.dp))

                // 2. Promo Carousel
                PromoCarousel(promo1, promo2, promo3)

                Spacer(Modifier.height(24.dp))

                // 3. Service Grid
                ServicesGrid(servicesIcon, afishaIcon, aviaIcon, productsIcon)

                Spacer(Modifier.height(24.dp))

                // 4. Freedom Feed (News)
                NewsFeed(feed1, feed2)

                Spacer(Modifier.height(24.dp))

                // 5. Мой банк Card Container
                MyBankCardContainer(refreshIcon, qrIcon, phoneIcon, addCardIcon, walletIcon)

                Spacer(Modifier.height(16.dp))

                // 6. Primary Action Button
                PrimaryActionButton()

                Spacer(Modifier.height(100.dp)) // Spacing for navigation bar on client
            }
        }
    }

    @Composable
    private fun HeaderWidget(
        avatarImage: Int,
        chevronRightIcon: Int,
        shieldIcon: Int,
        notificationIcon: Int
    ) {
        Row(Modifier.fillMaxWidth().padding(16.dp, 48.dp, 16.dp, 12.dp), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
            // Profile clickable section
            Row(Modifier.onClick(HostAction("TOAST:Профиль пользователя") as Action), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier
                    .size(40.dp)
                    .clip(RemoteRoundedCornerShape(20.dp, 20.dp, 20.dp, 20.dp))
                    .background(COLOR_ITEM_HIGHLIGHT.rc)
                    .border(1.dp, COLOR_BORDER_MUTED.rc, RemoteRoundedCornerShape(20.dp))
                ) {
                    Image(RemoteBitmapFromId(avatarImage), "Avatar", Modifier.fillMaxSize().clip(RemoteRoundedCornerShape(20.dp, 20.dp, 20.dp, 20.dp)))
                }
                Spacer(Modifier.width(12.dp))
                Text("Данияр", color = COLOR_TEXT_WHITE.rc, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(4.dp))
                Box(Modifier.size(32.dp), contentAlignment = Alignment.Center) {
                    Image(RemoteBitmapFromId(chevronRightIcon), "chevron", Modifier.fillMaxSize())
                }
            }
            
            Box(Modifier.weight(1f))
            
            // Stats and Notifications section
            Row(horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                Row(Modifier
                    .clip(RemoteRoundedCornerShape(999.dp, 999.dp, 999.dp, 999.dp))
                    .background(COLOR_BRAND_BLUE_BG_15.rc)
                    .border(1.dp, COLOR_BRAND_BLUE_BORDER_30.rc, RemoteRoundedCornerShape(999.dp))
                    .padding(12.dp, 6.dp, 12.dp, 6.dp)
                    .onClick(HostAction("TOAST:Детали баланса") as Action),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("5 366 ₸", color = COLOR_BRAND_BLUE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(6.dp))
                    Box(Modifier
                        .size(14.dp)
                        .clip(RemoteRoundedCornerShape(7.dp, 7.dp, 7.dp, 7.dp))
                        .background(COLOR_BRAND_BLUE.rc),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(RemoteBitmapFromId(shieldIcon), "shield", Modifier.size(10.dp))
                    }
                }
                Spacer(Modifier.width(8.dp))
                Box(Modifier
                    .size(40.dp)
                    .clip(RemoteRoundedCornerShape(20.dp, 20.dp, 20.dp, 20.dp))
                    .onClick(HostAction("TOAST:Открытие уведомлений") as Action),
                    contentAlignment = Alignment.Center
                ) {
                    Image(RemoteBitmapFromId(notificationIcon), "notifications", Modifier.size(28.dp))
                }
            }
        }
    }

    @Composable
    private fun PromoCarousel(promo1: Int, promo2: Int, promo3: Int) {
        Row(Modifier.fillMaxWidth().horizontalScroll().padding(16.dp, 8.dp, 16.dp, 8.dp)) {
            // Promo Card 1: Exclusive Japan offer
            ImagePromoCard(
                title = "Эксклюзив из Японии",
                subtitle = "С кешбэком до 26%",
                imageRes = promo1,
                actionName = "Эксклюзив из Японии"
            )
            
            Spacer(Modifier.width(12.dp))
            
            // Promo Card 2: Savings account
            TextPromoCard(
                title = "Двойная выгода",
                subtitle = "Накопительный счет",
                bgValue = "20000",
                bgColor = 0xFF18253B.toInt(),
                overlayColor = COLOR_BRAND_BLUE_BG_10,
                actionName = "Двойная выгода"
            )
            
            Spacer(Modifier.width(12.dp))
            
            // Promo Card 3: Travel Insurance
            ImagePromoCard(
                title = "Travel Insurance",
                subtitle = "Protection for your journey",
                imageRes = promo3,
                actionName = "Travel Insurance"
            )
        }
    }

    @Composable
    private fun ImagePromoCard(
        title: String,
        subtitle: String,
        imageRes: Int,
        actionName: String
    ) {
        Box(Modifier
            .width(260.dp)
            .height(140.dp)
            .clip(RemoteRoundedCornerShape(24.dp, 24.dp, 24.dp, 24.dp))
            .background(COLOR_CARD_BACKGROUND.rc)
            .onClick(HostAction("TOAST:$actionName") as Action)
        ) {
            Image(RemoteBitmapFromId(imageRes), "Promo", Modifier.fillMaxSize())
            Column(Modifier
                .fillMaxSize()
                .clip(RemoteRoundedCornerShape(24.dp, 24.dp, 24.dp, 24.dp))
                .background(COLOR_OVERLAY_DARK.rc)
                .padding(12.dp)
            ) {
                Box(Modifier.weight(1f))
                Text(title, color = COLOR_TEXT_WHITE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text(subtitle, color = COLOR_TEXT_SECONDARY.rc, fontSize = 11.sp)
            }
        }
    }

    @Composable
    private fun TextPromoCard(
        title: String,
        subtitle: String,
        bgValue: String,
        bgColor: Int,
        overlayColor: Color,
        actionName: String
    ) {
        Box(Modifier
            .width(260.dp)
            .height(140.dp)
            .clip(RemoteRoundedCornerShape(24.dp, 24.dp, 24.dp, 24.dp))
            .background(Color(bgColor).rc)
            .onClick(HostAction("TOAST:$actionName") as Action)
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(bgValue, color = Color(0x1AFFFFFF).rc, fontSize = 60.sp, fontWeight = FontWeight.Bold)
            }
            Column(Modifier
                .fillMaxSize()
                .clip(RemoteRoundedCornerShape(24.dp, 24.dp, 24.dp, 24.dp))
                .background(overlayColor.rc)
                .padding(12.dp)
            ) {
                Box(Modifier.weight(1f))
                Text(title, color = COLOR_TEXT_WHITE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text(subtitle, color = COLOR_TEXT_SECONDARY.rc, fontSize = 11.sp)
            }
        }
    }

    @Composable
    private fun ServicesGrid(
        servicesIcon: Int,
        afishaIcon: Int,
        aviaIcon: Int,
        productsIcon: Int
    ) {
        Row(Modifier.fillMaxWidth().padding(16.dp, 12.dp, 16.dp, 12.dp)) {
            ServiceGridItem(
                title = "Все сервисы",
                iconRes = servicesIcon,
                iconPadding = 15f,
                actionName = "Открытие всех сервисов"
            )
            ServiceGridItem(
                title = "Афиша",
                iconRes = afishaIcon,
                iconPadding = 18f,
                badgeText = "до 19%",
                actionName = "Открытие Афиши"
            )
            ServiceGridItem(
                title = "Авиа",
                iconRes = aviaIcon,
                iconPadding = 16f,
                badgeText = "до 11%",
                actionName = "Открытие Авиа"
            )
            ServiceGridItem(
                title = "Продукты",
                iconRes = productsIcon,
                iconPadding = 18f,
                badgeText = "до 26%",
                actionName = "Открытие Продуктов"
            )
        }
    }

    @Composable
    private fun RemoteRowScope.ServiceGridItem(
        title: String,
        iconRes: Int,
        iconPadding: Float,
        badgeText: String? = null,
        actionName: String
    ) {
        Column(Modifier.weight(1f).onClick(HostAction("TOAST:$actionName") as Action), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.width(56.dp).height(60.dp), contentAlignment = Alignment.Center) {
                Box(Modifier.size(56.dp).clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp)).background(COLOR_CARD_BACKGROUND.rc)) {
                    Image(RemoteBitmapFromId(iconRes), title, Modifier.padding(iconPadding.dp).fillMaxSize())
                }
                if (badgeText != null) {
                    Box(Modifier
                        .offset(0.dp, 46.dp)
                        .clip(RemoteRoundedCornerShape(999.dp, 999.dp, 999.dp, 999.dp))
                        .background(COLOR_BRAND_BLUE.rc)
                        .border(1.dp, COLOR_BACKGROUND.rc, RemoteRoundedCornerShape(999.dp))
                        .padding(8.dp, 2.dp, 8.dp, 2.dp)
                    ) {
                        Text(badgeText, color = COLOR_TEXT_WHITE.rc, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(title, color = COLOR_TEXT_MUTED.rc, fontSize = 10.sp, fontWeight = FontWeight.Medium)
        }
    }

    @Composable
    private fun NewsFeed(feed1: Int, feed2: Int) {
        Column(Modifier
            .fillMaxWidth()
            .padding(16.dp, 8.dp, 16.dp, 8.dp)
            .clip(RemoteRoundedCornerShape(24.dp, 24.dp, 24.dp, 24.dp))
            .background(COLOR_CARD_BACKGROUND.rc)
            .border(1.dp, COLOR_BORDER_WHITE_5.rc, RemoteRoundedCornerShape(24.dp))
            .padding(12.dp)
        ) {
            Text("Лента", Modifier.padding(8.dp, 4.dp, 8.dp, 8.dp), color = COLOR_TEXT_WHITE.rc, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            
            FeedItem(
                title = "Куда сходить в Алматы в конце мая — от Оруэлла до Онегина",
                meta = "24 мая • Культура",
                imageRes = feed1,
                actionName = "Культурный Алматы"
            )

            Box(Modifier.fillMaxWidth().height(1.dp).background(COLOR_ITEM_HIGHLIGHT.rc).padding(8.dp, 0.dp, 8.dp, 0.dp))

            FeedItem(
                title = "Казахстанцев при въезде в Европу ждут новые биометрические правила",
                meta = "Вчера • Путешествия",
                imageRes = feed2,
                actionName = "Биометрические правила"
            )
        }
    }

    @Composable
    private fun FeedItem(
        title: String,
        meta: String,
        imageRes: Int,
        actionName: String
    ) {
        Row(Modifier.fillMaxWidth().padding(8.dp, 8.dp, 8.dp, 8.dp).onClick(HostAction("TOAST:$actionName") as Action), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(80.dp).clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp)).background(COLOR_ITEM_HIGHLIGHT.rc)) {
                Image(RemoteBitmapFromId(imageRes), "feed item", Modifier.fillMaxSize().clip(RemoteRoundedCornerShape(12.dp, 12.dp, 12.dp, 12.dp)))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = COLOR_TEXT_WHITE.rc, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(4.dp))
                Text(meta, color = COLOR_TEXT_SECONDARY.rc, fontSize = 10.sp)
            }
        }
    }

    @Composable
    private fun MyBankCardContainer(
        refreshIcon: Int,
        qrIcon: Int,
        phoneIcon: Int,
        addCardIcon: Int,
        walletIcon: Int
    ) {
        Column(Modifier
            .fillMaxWidth()
            .padding(16.dp, 8.dp, 16.dp, 8.dp)
            .clip(RemoteRoundedCornerShape(24.dp, 24.dp, 24.dp, 24.dp))
            .background(COLOR_CARD_BACKGROUND.rc)
            .padding(16.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.CenterVertically) {
                Text("Мой банк", Modifier.weight(1f), color = COLOR_TEXT_WHITE.rc, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Box(Modifier.size(24.dp).onClick(HostAction("TOAST:Обновить баланс") as Action), contentAlignment = Alignment.Center) {
                    Image(RemoteBitmapFromId(refreshIcon), "refresh", Modifier.fillMaxSize())
                }
            }

            Spacer(Modifier.height(16.dp))

            Row(Modifier.fillMaxWidth().horizontalScroll()) {
                QuickActionButton(text = "QR", iconRes = qrIcon, actionName = "Открытие QR-сканера")
                Spacer(Modifier.width(8.dp))
                QuickActionButton(text = "По номеру телефона", iconRes = phoneIcon, actionName = "Перевод по номеру телефона")
                Spacer(Modifier.width(8.dp))
                QuickActionButton(text = "Пополнить", iconRes = addCardIcon, actionName = "Пополнение карт")
            }

            Spacer(Modifier.height(20.dp))

            CardRow(
                title = "My Card",
                subtitle = "Депозитная карта **0001",
                amount = "12 082,09 ₸",
                amountColor = COLOR_BRAND_GREEN,
                iconType = CardIconType.Visa,
                action = HostAction("NAVIGATE:http://10.0.2.2:8080/v1/screen/playground") as Action
            )

            Spacer(Modifier.height(12.dp))
            Box(Modifier.fillMaxWidth().height(1.dp).background(COLOR_ITEM_HIGHLIGHT.rc))
            Spacer(Modifier.height(12.dp))

            CardRow(
                title = "Invest Card",
                subtitle = "Инвестиционная **7271",
                amount = "0,00 $",
                amountColor = COLOR_TEXT_WHITE,
                iconType = CardIconType.Wallet(walletIcon),
                action = HostAction("TOAST:Детали Invest Card") as Action
            )

            Spacer(Modifier.height(20.dp))

            Row(Modifier
                .fillMaxWidth()
                .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
                .background(COLOR_ITEM_HIGHLIGHT.rc)
                .padding(16.dp, 14.dp, 16.dp, 14.dp)
                .onClick(HostAction("TOAST:Переход в раздел Мой банк") as Action)
            ) {
                Box(Modifier.weight(1f))
                Text("Перейти в Мой банк", color = COLOR_TEXT_WHITE.rc, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                Box(Modifier.weight(1f))
            }
        }
    }

    @Composable
    private fun QuickActionButton(
        text: String,
        iconRes: Int,
        actionName: String
    ) {
        Row(Modifier
            .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
            .background(COLOR_ITEM_HIGHLIGHT.rc)
            .padding(16.dp, 10.dp, 16.dp, 10.dp)
            .onClick(HostAction("TOAST:$actionName") as Action)
        ) {
            Box(Modifier.size(16.dp)) {
                Image(RemoteBitmapFromId(iconRes), text, Modifier.fillMaxSize())
            }
            Spacer(Modifier.width(6.dp))
            Text(text, color = COLOR_TEXT_WHITE.rc, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
    }

    sealed class CardIconType {
        object Visa : CardIconType()
        data class Wallet(val iconRes: Int) : CardIconType()
    }

    @Composable
    private fun CardRow(
        title: String,
        subtitle: String,
        amount: String,
        amountColor: Color,
        iconType: CardIconType,
        action: Action
    ) {
        Row(Modifier.fillMaxWidth().onClick(action)) {
            when (iconType) {
                is CardIconType.Visa -> {
                    Box(Modifier
                        .width(48.dp)
                        .height(32.dp)
                        .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                        .background(COLOR_BRAND_GREEN.rc),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("VISA", color = COLOR_BRAND_GREEN_TEXT.rc, fontSize = 10.sp, fontWeight = FontWeight.Black)
                    }
                }
                is CardIconType.Wallet -> {
                    Box(Modifier
                        .width(48.dp)
                        .height(32.dp)
                        .clip(RemoteRoundedCornerShape(8.dp, 8.dp, 8.dp, 8.dp))
                        .background(COLOR_ITEM_HIGHLIGHT.rc)
                    ) {
                        Image(RemoteBitmapFromId(iconType.iconRes), "wallet", Modifier.padding(8.dp, 4.dp, 8.dp, 4.dp).fillMaxSize())
                    }
                }
            }
            
            Spacer(Modifier.width(12.dp))
            
            Column(Modifier.weight(1f)) {
                Text(title, color = COLOR_TEXT_WHITE.rc, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text(subtitle, color = COLOR_TEXT_SECONDARY.rc, fontSize = 11.sp)
            }
            
            Text(amount, color = amountColor.rc, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        }
    }

    @Composable
    private fun PrimaryActionButton() {
        Row(Modifier
            .fillMaxWidth()
            .padding(16.dp, 8.dp, 16.dp, 8.dp)
            .clip(RemoteRoundedCornerShape(16.dp, 16.dp, 16.dp, 16.dp))
            .background(COLOR_BRAND_GREEN.rc)
            .padding(16.dp, 16.dp, 16.dp, 16.dp)
            .onClick(HostAction("TOAST:Открыть новый продукт") as Action)
        ) {
            Box(Modifier.weight(1f))
            Text("Открыть новый продукт", color = COLOR_BRAND_GREEN_TEXT.rc, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Box(Modifier.weight(1f))
        }
    }
}
