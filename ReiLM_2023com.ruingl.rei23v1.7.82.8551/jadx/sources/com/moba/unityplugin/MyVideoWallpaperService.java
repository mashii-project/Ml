package com.moba.unityplugin;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;
import java.io.File;

/* loaded from: classes2.dex */
public class MyVideoWallpaperService extends WallpaperService {
    private static final String TAG = "MyVideoWallpaperService";

    @Override // android.service.wallpaper.WallpaperService
    public WallpaperService.Engine onCreateEngine() {
        return new VideoEngine();
    }

    /* loaded from: classes2.dex */
    private final class VideoEngine extends WallpaperService.Engine {
        MediaPlayer mediaPlayer;

        private VideoEngine() {
            super(MyVideoWallpaperService.this);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onCreate(SurfaceHolder surfaceHolder) {
            super.onCreate(surfaceHolder);
            isPreview();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onDestroy() {
            super.onDestroy();
            isPreview();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceCreated(SurfaceHolder surfaceHolder) {
            super.onSurfaceCreated(surfaceHolder);
            isPreview();
            createMediaPlayer(surfaceHolder);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
            super.onSurfaceDestroyed(surfaceHolder);
            isPreview();
            destroyMediaPlayer();
        }

        private void createMediaPlayer(SurfaceHolder surfaceHolder) {
            try {
                File videoFile = getVideoFile(null);
                if (videoFile == null || !videoFile.exists()) {
                    return;
                }
                Uri fromFile = Uri.fromFile(videoFile);
                MediaPlayer mediaPlayer = new MediaPlayer();
                this.mediaPlayer = mediaPlayer;
                mediaPlayer.setSurface(surfaceHolder.getSurface());
                this.mediaPlayer.setDataSource(MyVideoWallpaperService.this, fromFile);
                this.mediaPlayer.setVideoScalingMode(2);
                this.mediaPlayer.setLooping(true);
                this.mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.moba.unityplugin.MyVideoWallpaperService.VideoEngine.1
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public void onPrepared(MediaPlayer mediaPlayer2) {
                        VideoEngine.this.mediaPlayer.start();
                    }
                });
                this.mediaPlayer.prepareAsync();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        private void destroyMediaPlayer() {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                try {
                    if (mediaPlayer.isPlaying()) {
                        this.mediaPlayer.stop();
                    }
                    this.mediaPlayer.release();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                this.mediaPlayer = null;
            }
        }

        private File getVideoFile(Context context) {
            try {
                Class<?> cls = Class.forName("com.moba.unityplugin.Wallpaper");
                Object invoke = cls.getMethod("getWallpaperVideoFile", Context.class).invoke(cls.getDeclaredMethod("getInstance", new Class[0]).invoke(cls, new Object[0]), context);
                if (invoke != null) {
                    return (File) invoke;
                }
                return null;
            } catch (Throwable th) {
                if (!Utile.isDebug()) {
                    return null;
                }
                Utile.LogError("MyVideoWallpaperService, VideoEngine, getVideoFile Throwable:" + th.toString());
                return null;
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            super.onSurfaceChanged(surfaceHolder, i, i2, i3);
            isPreview();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onVisibilityChanged(boolean z) {
            super.onVisibilityChanged(z);
            isPreview();
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer == null) {
                return;
            }
            try {
                if (z) {
                    if (!mediaPlayer.isPlaying()) {
                        this.mediaPlayer.start();
                    }
                } else if (mediaPlayer.isPlaying()) {
                    this.mediaPlayer.pause();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
