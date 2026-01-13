package m2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.lifecycle.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r implements i {

    /* renamed from: d, reason: collision with root package name */
    public final Context f2218d;

    /* renamed from: e, reason: collision with root package name */
    public final f2.c f2219e;

    /* renamed from: f, reason: collision with root package name */
    public final a2.b f2220f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f2221g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public Handler f2222h;

    /* renamed from: i, reason: collision with root package name */
    public ThreadPoolExecutor f2223i;

    /* renamed from: j, reason: collision with root package name */
    public ThreadPoolExecutor f2224j;

    /* renamed from: k, reason: collision with root package name */
    public a.a f2225k;

    public r(Context context, f2.c cVar) {
        a.a.j(context, "Context cannot be null");
        this.f2218d = context.getApplicationContext();
        this.f2219e = cVar;
        this.f2220f = s.f2226d;
    }

    public final void a() {
        synchronized (this.f2221g) {
            try {
                this.f2225k = null;
                Handler handler = this.f2222h;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f2222h = null;
                ThreadPoolExecutor threadPoolExecutor = this.f2224j;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f2223i = null;
                this.f2224j = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // m2.i
    public final void b(a.a aVar) {
        synchronized (this.f2221g) {
            this.f2225k = aVar;
        }
        synchronized (this.f2221g) {
            try {
                if (this.f2225k == null) {
                    return;
                }
                if (this.f2223i == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f2224j = threadPoolExecutor;
                    this.f2223i = threadPoolExecutor;
                }
                this.f2223i.execute(new z(8, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final f2.d c() {
        try {
            a2.b bVar = this.f2220f;
            Context context = this.f2218d;
            f2.c cVar = this.f2219e;
            bVar.getClass();
            Object[] objArr = {cVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            a0.m mVarA = f2.b.a(context, Collections.unmodifiableList(arrayList));
            int i4 = mVarA.f23a;
            if (i4 != 0) {
                throw new RuntimeException("fetchFonts failed (" + i4 + ")");
            }
            f2.d[] dVarArr = (f2.d[]) ((List) mVarA.f24b).get(0);
            if (dVarArr == null || dVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return dVarArr[0];
        } catch (PackageManager.NameNotFoundException e4) {
            throw new RuntimeException("provider not found", e4);
        }
    }
}
