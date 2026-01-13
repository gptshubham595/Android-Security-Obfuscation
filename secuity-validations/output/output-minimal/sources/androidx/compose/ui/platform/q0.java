package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q0 extends c4.d0 {

    /* renamed from: o, reason: collision with root package name */
    private final Choreographer f812o;

    /* renamed from: p, reason: collision with root package name */
    private final Handler f813p;

    /* renamed from: q, reason: collision with root package name */
    private final Object f814q;

    /* renamed from: r, reason: collision with root package name */
    private final j3.j f815r;

    /* renamed from: s, reason: collision with root package name */
    private List f816s;

    /* renamed from: t, reason: collision with root package name */
    private List f817t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f818u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f819v;

    /* renamed from: w, reason: collision with root package name */
    private final d f820w;

    /* renamed from: x, reason: collision with root package name */
    private final v.n1 f821x;

    /* renamed from: y, reason: collision with root package name */
    public static final c f810y = new c(null);

    /* renamed from: z, reason: collision with root package name */
    public static final int f811z = 8;
    private static final i3.g A = i3.h.b(a.f822n);
    private static final ThreadLocal B = new b();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f822n = new a();

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.compose.ui.platform.q0$a$a, reason: collision with other inner class name */
        static final class C0013a extends o3.l implements u3.p {

            /* renamed from: q, reason: collision with root package name */
            int f823q;

            C0013a(m3.d dVar) {
                super(2, dVar);
            }

            @Override // o3.a
            public final m3.d o(Object obj, m3.d dVar) {
                return new C0013a(dVar);
            }

            @Override // o3.a
            public final Object r(Object obj) {
                n3.b.e();
                if (this.f823q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3.q.b(obj);
                return Choreographer.getInstance();
            }

            @Override // u3.p
            /* renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object f(c4.g0 g0Var, m3.d dVar) {
                return ((C0013a) o(g0Var, dVar)).r(i3.x.f2830a);
            }
        }

        a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final m3.g a() {
            q0 q0Var = new q0(r0.b() ? Choreographer.getInstance() : (Choreographer) c4.g.c(c4.s0.c(), new C0013a(null)), g2.c.a(Looper.getMainLooper()), null);
            return q0Var.t(q0Var.L());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends ThreadLocal {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m3.g initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("no Looper on this thread");
            }
            q0 q0Var = new q0(choreographer, g2.c.a(looperMyLooper), null);
            return q0Var.t(q0Var.L());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c {
        public /* synthetic */ c(v3.h hVar) {
            this();
        }

        public final m3.g a() {
            if (r0.b()) {
                return b();
            }
            m3.g gVar = (m3.g) q0.B.get();
            if (gVar != null) {
                return gVar;
            }
            throw new IllegalStateException("no AndroidUiDispatcher for this thread");
        }

        public final m3.g b() {
            return (m3.g) q0.A.getValue();
        }

        private c() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d implements Choreographer.FrameCallback, Runnable {
        d() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j5) {
            q0.this.f813p.removeCallbacks(this);
            q0.this.O();
            q0.this.N(j5);
        }

        @Override // java.lang.Runnable
        public void run() {
            q0.this.O();
            Object obj = q0.this.f814q;
            q0 q0Var = q0.this;
            synchronized (obj) {
                try {
                    if (q0Var.f816s.isEmpty()) {
                        q0Var.K().removeFrameCallback(this);
                        q0Var.f819v = false;
                    }
                    i3.x xVar = i3.x.f2830a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public /* synthetic */ q0(Choreographer choreographer, Handler handler, v3.h hVar) {
        this(choreographer, handler);
    }

    private final Runnable M() {
        Runnable runnable;
        synchronized (this.f814q) {
            runnable = (Runnable) this.f815r.q();
        }
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(long j5) {
        synchronized (this.f814q) {
            if (this.f819v) {
                this.f819v = false;
                List list = this.f816s;
                this.f816s = this.f817t;
                this.f817t = list;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((Choreographer.FrameCallback) list.get(i5)).doFrame(j5);
                }
                list.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        boolean z4;
        do {
            Runnable runnableM = M();
            while (runnableM != null) {
                runnableM.run();
                runnableM = M();
            }
            synchronized (this.f814q) {
                if (this.f815r.isEmpty()) {
                    z4 = false;
                    this.f818u = false;
                } else {
                    z4 = true;
                }
            }
        } while (z4);
    }

    public final Choreographer K() {
        return this.f812o;
    }

    public final v.n1 L() {
        return this.f821x;
    }

    public final void P(Choreographer.FrameCallback frameCallback) {
        synchronized (this.f814q) {
            try {
                this.f816s.add(frameCallback);
                if (!this.f819v) {
                    this.f819v = true;
                    this.f812o.postFrameCallback(this.f820w);
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Q(Choreographer.FrameCallback frameCallback) {
        synchronized (this.f814q) {
            this.f816s.remove(frameCallback);
        }
    }

    @Override // c4.d0
    public void l(m3.g gVar, Runnable runnable) {
        synchronized (this.f814q) {
            try {
                this.f815r.addLast(runnable);
                if (!this.f818u) {
                    this.f818u = true;
                    this.f813p.post(this.f820w);
                    if (!this.f819v) {
                        this.f819v = true;
                        this.f812o.postFrameCallback(this.f820w);
                    }
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private q0(Choreographer choreographer, Handler handler) {
        this.f812o = choreographer;
        this.f813p = handler;
        this.f814q = new Object();
        this.f815r = new j3.j();
        this.f816s = new ArrayList();
        this.f817t = new ArrayList();
        this.f820w = new d();
        this.f821x = new s0(choreographer, this);
    }
}
