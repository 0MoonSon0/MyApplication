package com.example.myapplication;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private ImageView imageMercury, imageVenus, imageEarth, imageMars;
    private View layoutMercury, layoutVenus, layoutEarth, layoutMars;
    private TextView tvPlanetInfo;

    private NotificationManager notificationManager;
    private static final String CHANNEL_ID = "SPACE_CHANNEL";
    private static final int PERMISSION_REQUEST_CODE = 100;

    // ID для разных уведомлений (чтобы они не перезаписывали друг друга)
    private static int NOTIFY_ID = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupNotifications();
        showMercury();

        requestNotificationPermission();

        // Проверяем, было ли приложение открыто по клику на уведомление
        checkNotificationIntent();
    }

    private void initializeViews() {
        imageMercury = findViewById(R.id.imageMercury);
        imageVenus = findViewById(R.id.imageVenus);
        imageEarth = findViewById(R.id.imageEarth);
        imageMars = findViewById(R.id.imageMars);

        layoutMercury = findViewById(R.id.layoutMercury);
        layoutVenus = findViewById(R.id.layoutVenus);
        layoutEarth = findViewById(R.id.layoutEarth);
        layoutMars = findViewById(R.id.layoutMars);

        tvPlanetInfo = findViewById(R.id.tvPlanetInfo);
    }

    private void setupNotifications() {
        notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        createNotificationChannel();
    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this,
                    android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                        PERMISSION_REQUEST_CODE);
            }
        }
    }

    private void checkNotificationIntent() {
        // Если приложение было открыто из уведомления, можно показать дополнительную информацию
        if (getIntent() != null && getIntent().getExtras() != null) {
            String planet = getIntent().getExtras().getString("planet", "");
            if (!planet.isEmpty()) {
                showToast("Добро пожаловать в раздел " + planet + "! 🌟");
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                showToast("Разрешение на уведомления получено! 🌟");
            }
        }
    }

    // Методы для переключения планет
    public void onMercuryClick(View view) {
        hideAllPlanets();
        showMercury();
        tvPlanetInfo.setText("☿ Меркурий - самая маленькая и быстрая планета!");
        showPlanetNotification("Меркурий",
                "Самая маленькая планета в Солнечной системе!",
                "📚 Подробнее о Меркурии:\n\n" +
                        "• Диаметр: 4,879 км\n" +
                        "• Расстояние от Солнца: 58 млн км\n" +
                        "• Год: 88 земных дней\n" +
                        "• Температура: от -180°C до +430°C\n" +
                        "• Спутники: нет\n\n" +
                        "Меркурий совершает полный оборот вокруг Солнца всего за 88 земных дней!");
    }

    public void onVenusClick(View view) {
        hideAllPlanets();
        showVenus();
        tvPlanetInfo.setText("♀ Венера - утренняя звезда с кислотными облаками!");
        showPlanetNotification("Венера",
                "Самая горячая планета - температура до 470°C!",
                "📚 Подробнее о Венере:\n\n" +
                        "• Диаметр: 12,104 км\n" +
                        "• Расстояние от Солнца: 108 млн км\n" +
                        "• Год: 225 земных дней\n" +
                        "• Температура: +470°C\n" +
                        "• Атмосфера: 96% CO₂\n\n" +
                        "Венера вращается в обратную сторону - солнце восходит на западе!");
    }

    public void onEarthClick(View view) {
        hideAllPlanets();
        showEarth();
        tvPlanetInfo.setText("🌍 Земля - голубая планета, дом для человечества!");
        showPlanetNotification("Земля",
                "Единственная планета с подтвержденной жизнью!",
                "📚 Подробнее о Земле:\n\n" +
                        "• Диаметр: 12,742 км\n" +
                        "• Расстояние от Солнца: 150 млн км\n" +
                        "• Год: 365.25 дней\n" +
                        "• Температура: в среднем +15°C\n" +
                        "• Спутник: Луна\n\n" +
                        "Земля - единственная известная планета, на которой есть жизнь!");
    }

    public void onMarsClick(View view) {
        hideAllPlanets();
        showMars();
        tvPlanetInfo.setText("♂ Марс - красная планета с гигантскими вулканами!");
        showPlanetNotification("Марс",
                "Имеет самый высокий вулкан в Солнечной системе - Олимп!",
                "📚 Подробнее о Марсе:\n\n" +
                        "• Диаметр: 6,779 км\n" +
                        "• Расстояние от Солнца: 228 млн км\n" +
                        "• Год: 687 земных дней\n" +
                        "• Температура: от -153°C до +20°C\n" +
                        "• Спутники: Фобос и Деймос\n\n" +
                        "Вулкан Олимп на Марсе в 3 раза выше Эвереста!");
    }

    private void showMercury() {
        imageMercury.setVisibility(View.VISIBLE);
        layoutMercury.setVisibility(View.VISIBLE);
    }

    private void showVenus() {
        imageVenus.setVisibility(View.VISIBLE);
        layoutVenus.setVisibility(View.VISIBLE);
    }

    private void showEarth() {
        imageEarth.setVisibility(View.VISIBLE);
        layoutEarth.setVisibility(View.VISIBLE);
    }

    private void showMars() {
        imageMars.setVisibility(View.VISIBLE);
        layoutMars.setVisibility(View.VISIBLE);
    }

    private void hideAllPlanets() {
        imageMercury.setVisibility(View.INVISIBLE);
        imageVenus.setVisibility(View.INVISIBLE);
        imageEarth.setVisibility(View.INVISIBLE);
        imageMars.setVisibility(View.INVISIBLE);

        layoutMercury.setVisibility(View.INVISIBLE);
        layoutVenus.setVisibility(View.INVISIBLE);
        layoutEarth.setVisibility(View.INVISIBLE);
        layoutMars.setVisibility(View.INVISIBLE);
    }

    // === МЕРКУРИЙ ===
    public void onCraterClick(View view) {
        showToast("🪐 Кратеры Меркурия: Самый большой - Равнина Жары, диаметром 1550 км!");
    }

    public void onTemperatureClick(View view) {
        showToast("🌡️ Температура: От -180°C ночью до +430°C днем - самый большой перепад!");
    }

    public void onFactsClick(View view) {
        showToast("📚 Интересно: У Меркурия нет спутников и атмосферы!");
    }

    // === ВЕНЕРА ===
    public void onVenusAtmosphereClick(View view) {
        showToast("🌫️ Атмосфера Венеры: 96% углекислого газа, давление в 92 раза выше земного!");
    }

    public void onVenusTemperatureClick(View view) {
        showToast("🔥 Температура: +470°C - горячее, чем на Меркурии, из-за парникового эффекта!");
    }

    public void onVenusRotationClick(View view) {
        showToast("🔄 Вращение: Венера вращается в обратную сторону - солнце восходит на западе!");
    }

    // === ЗЕМЛЯ ===
    public void onEarthOceansClick(View view) {
        showToast("🌊 Океаны: Покрывают 71% поверхности, содержат 97% воды планеты!");
    }

    public void onEarthMoonClick(View view) {
        showToast("🌙 Луна: Единственный естественный спутник, влияет на приливы и отливы!");
    }

    public void onEarthLifeClick(View view) {
        showToast("🌿 Жизнь: Единственная известная планета с живыми организмами!");
    }

    // === МАРС ===
    public void onMarsOlympusClick(View view) {
        showToast("🏔️ Олимп: Самый высокий вулкан в Солнечной системе - 21 км высотой!");
    }

    public void onMarsRoversClick(View view) {
        showToast("🤖 Марсоходы: Curiosity, Perseverance и другие изучают красную планету!");
    }

    public void onMarsWaterClick(View view) {
        showToast("💧 Вода: На Марсе есть лед на полюсах и следы древних рек!");
    }

    // Улучшенные уведомления с возможностью открытия
    private void showPlanetNotification(String title, String shortText, String fullText) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this,
                    android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                return;
            }
        }

        // Создаем Intent для открытия приложения
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("planet", title);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                NOTIFY_ID,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // Создаем уведомление с расширенным текстом
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("🌌 " + title)
                .setContentText(shortText)
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText(fullText))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .addAction(android.R.drawable.ic_dialog_info, "Открыть", pendingIntent);

        notificationManager.notify(NOTIFY_ID, builder.build());
        NOTIFY_ID++; // Увеличиваем ID для следующего уведомления
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Космические факты",
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("Интересные факты о планетах Солнечной системы");
            channel.enableVibration(true);
            channel.setVibrationPattern(new long[]{100, 200, 100, 200});
            notificationManager.createNotificationChannel(channel);
        }
    }

    private void showToast(String message) {
        Toast toast = Toast.makeText(this, message, Toast.LENGTH_LONG);
        toast.setGravity(Gravity.CENTER, 0, 0);
        toast.show();
    }
}