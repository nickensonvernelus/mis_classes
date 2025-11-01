package com.devst.myapplication;


import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.MediaController;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
// Librerías del WebView
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import android.content.Intent;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private static final int PICK_IMAGE_REQUEST = 1;
    private RecyclerView recyclerView;
    private ImageAdapter imageAdapter;
    private List<Uri> imageUriList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btnSelectImage = findViewById(R.id.btnSelectImage);
        recyclerView = findViewById(R.id.recyclerView);

        // Configurar el RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        imageAdapter = new ImageAdapter(this, imageUriList);
        recyclerView.setAdapter(imageAdapter);

        // Configuración del VideoView para reproducir un video local
        VideoView videoView = findViewById(R.id.videoView);

        // Construye la URI del video almacenado en res/raw
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.trailer;
        //Construye la URI del video en la cadena RAW
        Uri uri = Uri.parse(videoPath);
        //convierte la cadena en un URI valido
        videoView.setVideoURI(uri);

        // Agrega controles de reproducción (play, pausa, avanzar, etc.)
        MediaController mediaController = new MediaController(this);
        //crae un medio contrlador de medios
        videoView.setMediaController(mediaController);
        //asigna el contralador de medios al VideView
        mediaController.setAnchorView(videoView);

        // Inicia la reproducción del video
        videoView.start();

        // --- Configuración del WebView para cargar un video de YouTube ---
        WebView webView = findViewById(R.id.webView); // Obtiene la referencia al WebView definido en el layout
        // Obtiene la configuración del WebView
        WebSettings webSettings = webView.getSettings();
        // Habilita JavaScript para poder cargar contenido dinámico como YouTube
        webSettings.setJavaScriptEnabled(true);
        // URL del video de YouTube en formato embed (debe comenzar con "https://www.youtube.com/embed/")
        String videoUrl = "https://www.youtube.com/shorts/fgudaKuCiHo";
        // Asigna un WebViewClient para asegurarse de que el contenido se cargue dentro del WebView
        // en lugar de abrir un navegador externo
        webView.setWebViewClient(new WebViewClient());
        // Carga la URL del video dentro del WebView
        webView.loadUrl(videoUrl);
        //comfiguracion el boton para reproducir un sonido cuando se preciona
        findViewById(R.id.reproducir).setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                MediaPlayer mediaPlayer = MediaPlayer.create(MainActivity.this,R.raw.sonido);
                mediaPlayer.start();

                //listener para librar los recursos del Mediaplayer cuando el sonido termina
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mp) {
                        mp.release();
                    }
                });

            }
        });
    }
}
