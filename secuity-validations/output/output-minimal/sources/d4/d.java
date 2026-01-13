package d4;

import android.os.Handler;
import android.os.Looper;
import c4.k;
import c4.n0;
import c4.n1;
import c4.s0;
import i3.x;
import java.util.concurrent.CancellationException;
import m3.g;
import u3.l;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d extends e implements n0 {

    /* renamed from: o, reason: collision with root package name */
    private final Handler f1890o;

    /* renamed from: p, reason: collision with root package name */
    private final String f1891p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f1892q;

    /* renamed from: r, reason: collision with root package name */
    private final d f1893r;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ k f1894m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ d f1895n;

        public a(k kVar, d dVar) {
            this.f1894m = kVar;
            this.f1895n = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f1894m.F(this.f1895n, x.f2830a);
        }
    }

    private d(Handler handler, String str, boolean z4) {
        super(null);
        this.f1890o = handler;
        this.f1891p = str;
        this.f1892q = z4;
        this.f1893r = z4 ? this : new d(handler, str, true);
    }

    private final void G(g gVar, Runnable runnable) {
        n1.d(gVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        s0.b().l(gVar, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x I(d dVar, Runnable runnable, Throwable th) {
        dVar.f1890o.removeCallbacks(runnable);
        return x.f2830a;
    }

    @Override // d4.e
    /* renamed from: H, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d E() {
        return this.f1893r;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f1890o == this.f1890o && dVar.f1892q == this.f1892q;
    }

    public int hashCode() {
        return System.identityHashCode(this.f1890o) ^ (this.f1892q ? 1231 : 1237);
    }

    @Override // c4.n0
    public void i(long j5, k kVar) {
        final a aVar = new a(kVar, this);
        if (this.f1890o.postDelayed(aVar, y3.g.i(j5, 4611686018427387903L))) {
            kVar.G(new l() { // from class: d4.c
                @Override // u3.l
                public final Object i(Object obj) {
                    return d.I(this.f1888m, aVar, (Throwable) obj);
                }
            });
        } else {
            G(kVar.d(), aVar);
        }
    }

    @Override // c4.d0
    public void l(g gVar, Runnable runnable) {
        if (this.f1890o.post(runnable)) {
            return;
        }
        G(gVar, runnable);
    }

    @Override // c4.d0
    public String toString() {
        String strD = D();
        if (strD != null) {
            return strD;
        }
        String string = this.f1891p;
        if (string == null) {
            string = this.f1890o.toString();
        }
        if (!this.f1892q) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // c4.d0
    public boolean u(g gVar) {
        return (this.f1892q && n.a(Looper.myLooper(), this.f1890o.getLooper())) ? false : true;
    }

    public /* synthetic */ d(Handler handler, String str, int i5, h hVar) {
        this(handler, (i5 & 2) != 0 ? null : str);
    }

    public d(Handler handler, String str) {
        this(handler, str, false);
    }
}
