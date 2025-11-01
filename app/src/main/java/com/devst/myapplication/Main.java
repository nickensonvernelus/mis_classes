package com.devst.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
//omportamos libreias de video descargado
import android.net.Uri;
import android.widget.MediaController;
import android.widget.VideoView;

public class Main extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle sevedInstanceState){
        super.onCreate(sevedInstanceState);
        setContentView(R.layout.activity_main);

        //configuracion del VideoView para reproducir un video local
        VideoView videoView = findViewById(R.id.videoView);
        //construye la URI del video en la cadena raw
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.trailer;
        //convierte la cadena en un uri valido
        Uri uri = Uri.parse(videoPath);
        //estaqblerce el video en el videoView usando la uri
        videoView.setVideoURI(uri);

        //asegurate controles de produccional videoView
        MediaController mediaController = new MediaController(this);
        //crear un controlador de medios
        videoView.setMediaController(mediaController);
        //asigna el controlador de medio al videoView
        mediaController.setAnchorView(videoView);
        //inica la rproducion del video
        videoView.start();
    }
}
