package m2;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f2195j = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static volatile j f2196k;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f2197a;

    /* renamed from: b, reason: collision with root package name */
    public final i.g f2198b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f2199c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f2200d;

    /* renamed from: e, reason: collision with root package name */
    public final f f2201e;

    /* renamed from: f, reason: collision with root package name */
    public final i f2202f;

    /* renamed from: g, reason: collision with root package name */
    public final a2.b f2203g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2204h;

    /* renamed from: i, reason: collision with root package name */
    public final d f2205i;

    public j(s sVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f2197a = reentrantReadWriteLock;
        this.f2199c = 3;
        i iVar = sVar.f2227a;
        this.f2202f = iVar;
        int i4 = sVar.f2228b;
        this.f2204h = i4;
        this.f2205i = sVar.f2229c;
        this.f2200d = new Handler(Looper.getMainLooper());
        this.f2198b = new i.g();
        this.f2203g = new a2.b(15);
        f fVar = new f(this);
        this.f2201e = fVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i4 == 0) {
            try {
                this.f2199c = 0;
            } catch (Throwable th) {
                this.f2197a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                iVar.b(new e(fVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static j a() {
        j jVar;
        synchronized (f2195j) {
            try {
                jVar = f2196k;
                if (!(jVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return jVar;
    }

    public final int b() {
        this.f2197a.readLock().lock();
        try {
            return this.f2199c;
        } finally {
            this.f2197a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.f2204h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f2197a.writeLock().lock();
        try {
            if (this.f2199c == 0) {
                return;
            }
            this.f2199c = 0;
            this.f2197a.writeLock().unlock();
            f fVar = this.f2201e;
            j jVar = fVar.f2190a;
            try {
                jVar.f2202f.b(new e(fVar));
            } catch (Throwable th) {
                jVar.d(th);
            }
        } finally {
            this.f2197a.writeLock().unlock();
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f2197a.writeLock().lock();
        try {
            this.f2199c = 2;
            arrayList.addAll(this.f2198b);
            this.f2198b.clear();
            this.f2197a.writeLock().unlock();
            this.f2200d.post(new h(arrayList, this.f2199c, th));
        } catch (Throwable th2) {
            this.f2197a.writeLock().unlock();
            throw th2;
        }
    }
}
