package com.twobigears.audio360;

/* loaded from: classes3.dex */
public class EngineInitSettings {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    /* JADX INFO: Access modifiers changed from: protected */
    public EngineInitSettings(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static long getCPtr(EngineInitSettings engineInitSettings) {
        if (engineInitSettings == null) {
            return 0L;
        }
        return engineInitSettings.swigCPtr;
    }

    protected void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                Audio360JNI.delete_EngineInitSettings(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void setAudioSettings(AudioSettings audioSettings) {
        Audio360JNI.EngineInitSettings_audioSettings_set(this.swigCPtr, this, AudioSettings.getCPtr(audioSettings), audioSettings);
    }

    public AudioSettings getAudioSettings() {
        long EngineInitSettings_audioSettings_get = Audio360JNI.EngineInitSettings_audioSettings_get(this.swigCPtr, this);
        if (EngineInitSettings_audioSettings_get == 0) {
            return null;
        }
        return new AudioSettings(EngineInitSettings_audioSettings_get, false);
    }

    public void setMemorySettings(MemorySettings memorySettings) {
        Audio360JNI.EngineInitSettings_memorySettings_set(this.swigCPtr, this, MemorySettings.getCPtr(memorySettings), memorySettings);
    }

    public MemorySettings getMemorySettings() {
        long EngineInitSettings_memorySettings_get = Audio360JNI.EngineInitSettings_memorySettings_get(this.swigCPtr, this);
        if (EngineInitSettings_memorySettings_get == 0) {
            return null;
        }
        return new MemorySettings(EngineInitSettings_memorySettings_get, false);
    }

    public void setPlatformSettings(PlatformSettings platformSettings) {
        Audio360JNI.EngineInitSettings_platformSettings_set(this.swigCPtr, this, PlatformSettings.getCPtr(platformSettings), platformSettings);
    }

    public PlatformSettings getPlatformSettings() {
        long EngineInitSettings_platformSettings_get = Audio360JNI.EngineInitSettings_platformSettings_get(this.swigCPtr, this);
        if (EngineInitSettings_platformSettings_get == 0) {
            return null;
        }
        return new PlatformSettings(EngineInitSettings_platformSettings_get, false);
    }

    public void setThreads(ThreadSettings threadSettings) {
        Audio360JNI.EngineInitSettings_threads_set(this.swigCPtr, this, ThreadSettings.getCPtr(threadSettings), threadSettings);
    }

    public ThreadSettings getThreads() {
        long EngineInitSettings_threads_get = Audio360JNI.EngineInitSettings_threads_get(this.swigCPtr, this);
        if (EngineInitSettings_threads_get == 0) {
            return null;
        }
        return new ThreadSettings(EngineInitSettings_threads_get, false);
    }

    public void setExperimental(Experimental experimental) {
        Audio360JNI.EngineInitSettings_experimental_set(this.swigCPtr, this, Experimental.getCPtr(experimental), experimental);
    }

    public Experimental getExperimental() {
        long EngineInitSettings_experimental_get = Audio360JNI.EngineInitSettings_experimental_get(this.swigCPtr, this);
        if (EngineInitSettings_experimental_get == 0) {
            return null;
        }
        return new Experimental(EngineInitSettings_experimental_get, false);
    }

    public EngineInitSettings() {
        this(Audio360JNI.new_EngineInitSettings(), true);
    }
}
