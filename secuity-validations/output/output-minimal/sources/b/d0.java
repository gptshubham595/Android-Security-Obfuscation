package b;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f1253a;

    /* renamed from: b, reason: collision with root package name */
    private final u3.a f1254b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f1255c;

    /* renamed from: d, reason: collision with root package name */
    private int f1256d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1257e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1258f;

    /* renamed from: g, reason: collision with root package name */
    private final List f1259g;

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f1260h;

    public d0(Executor executor, u3.a aVar) {
        v3.n.e(executor, "executor");
        v3.n.e(aVar, "reportFullyDrawn");
        this.f1253a = executor;
        this.f1254b = aVar;
        this.f1255c = new Object();
        this.f1259g = new ArrayList();
        this.f1260h = new Runnable() { // from class: b.c0
            @Override // java.lang.Runnable
            public final void run() {
                d0.d(this.f1251m);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d0 d0Var) {
        synchronized (d0Var.f1255c) {
            try {
                d0Var.f1257e = false;
                if (d0Var.f1256d == 0 && !d0Var.f1258f) {
                    d0Var.f1254b.a();
                    d0Var.b();
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f1255c) {
            try {
                this.f1258f = true;
                Iterator it = this.f1259g.iterator();
                while (it.hasNext()) {
                    ((u3.a) it.next()).a();
                }
                this.f1259g.clear();
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z4;
        synchronized (this.f1255c) {
            z4 = this.f1258f;
        }
        return z4;
    }
}
