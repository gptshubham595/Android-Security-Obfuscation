package i0;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final Handler f2703a = new Handler(Looper.getMainLooper());

    public static final long b() {
        return System.currentTimeMillis();
    }

    public static final Object c(long j5, final u3.a aVar) {
        Runnable runnable = new Runnable() { // from class: i0.a
            @Override // java.lang.Runnable
            public final void run() {
                b.d(aVar);
            }
        };
        f2703a.postDelayed(runnable, j5);
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(u3.a aVar) {
        aVar.a();
    }

    public static final void e(Object obj) {
        if ((obj instanceof Runnable ? (Runnable) obj : null) == null) {
            return;
        }
        f2703a.removeCallbacks((Runnable) obj);
    }
}
