package j1;

import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.View;
import c4.g0;
import c4.h0;
import c4.v1;
import i3.q;
import i3.x;
import java.util.function.Consumer;
import k1.r;
import k1.w;
import p0.q1;
import u3.p;
import y1.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c implements ScrollCaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    private final r f2897a;

    /* renamed from: b, reason: collision with root package name */
    private final o f2898b;

    /* renamed from: c, reason: collision with root package name */
    private final a f2899c;

    /* renamed from: d, reason: collision with root package name */
    private final View f2900d;

    /* renamed from: e, reason: collision with root package name */
    private final g0 f2901e;

    /* renamed from: f, reason: collision with root package name */
    private final g f2902f;

    /* renamed from: g, reason: collision with root package name */
    private int f2903g;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface a {
        void a();

        void b();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o3.l implements p {

        /* renamed from: q, reason: collision with root package name */
        int f2904q;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ Runnable f2906s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Runnable runnable, m3.d dVar) {
            super(2, dVar);
            this.f2906s = runnable;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            return c.this.new b(this.f2906s, dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            Object objE = n3.b.e();
            int i5 = this.f2904q;
            if (i5 == 0) {
                q.b(obj);
                g gVar = c.this.f2902f;
                this.f2904q = 1;
                if (gVar.g(0.0f, this) == objE) {
                    return objE;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            c.this.f2899c.b();
            this.f2906s.run();
            return x.f2830a;
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(g0 g0Var, m3.d dVar) {
            return ((b) o(g0Var, dVar)).r(x.f2830a);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: j1.c$c, reason: collision with other inner class name */
    static final class C0050c extends o3.l implements p {

        /* renamed from: q, reason: collision with root package name */
        int f2907q;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ ScrollCaptureSession f2909s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ Rect f2910t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ Consumer f2911u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0050c(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, m3.d dVar) {
            super(2, dVar);
            this.f2909s = scrollCaptureSession;
            this.f2910t = rect;
            this.f2911u = consumer;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            return c.this.new C0050c(this.f2909s, this.f2910t, this.f2911u, dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            Object objE = n3.b.e();
            int i5 = this.f2907q;
            if (i5 == 0) {
                q.b(obj);
                c cVar = c.this;
                ScrollCaptureSession scrollCaptureSession = this.f2909s;
                o oVarD = q1.d(this.f2910t);
                this.f2907q = 1;
                obj = cVar.e(scrollCaptureSession, oVarD, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            this.f2911u.accept(q1.b((o) obj));
            return x.f2830a;
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(g0 g0Var, m3.d dVar) {
            return ((C0050c) o(g0Var, dVar)).r(x.f2830a);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        Object f2912p;

        /* renamed from: q, reason: collision with root package name */
        Object f2913q;

        /* renamed from: r, reason: collision with root package name */
        int f2914r;

        /* renamed from: s, reason: collision with root package name */
        int f2915s;

        /* renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f2916t;

        /* renamed from: v, reason: collision with root package name */
        int f2918v;

        d(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f2916t = obj;
            this.f2918v |= Integer.MIN_VALUE;
            return c.this.e(null, null, this);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class f extends o3.l implements p {

        /* renamed from: q, reason: collision with root package name */
        boolean f2920q;

        /* renamed from: r, reason: collision with root package name */
        int f2921r;

        /* renamed from: s, reason: collision with root package name */
        /* synthetic */ float f2922s;

        f(m3.d dVar) {
            super(2, dVar);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            return u(((Number) obj).floatValue(), (m3.d) obj2);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            f fVar = c.this.new f(dVar);
            fVar.f2922s = ((Number) obj).floatValue();
            return fVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            n3.b.e();
            int i5 = this.f2921r;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z4 = this.f2920q;
                q.b(obj);
                long jO = ((o0.f) obj).o();
                return o3.b.b(z4 ? -Float.intBitsToFloat((int) (jO & 4294967295L)) : Float.intBitsToFloat((int) (jO & 4294967295L)));
            }
            q.b(obj);
            if (m.c(c.this.f2897a) == null) {
                a1.a.c("Required value was null.");
                throw new i3.f();
            }
            e.b.a(c.this.f2897a.y().j(w.f3158a.L()));
            throw null;
        }

        public final Object u(float f5, m3.d dVar) {
            return ((f) o(Float.valueOf(f5), dVar)).r(x.f2830a);
        }
    }

    public c(r rVar, o oVar, g0 g0Var, a aVar, View view) {
        this.f2897a = rVar;
        this.f2898b = oVar;
        this.f2899c = aVar;
        this.f2900d = view;
        this.f2901e = h0.e(g0Var, j1.f.f2926m);
        this.f2902f = new g(oVar.e(), new f(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(android.view.ScrollCaptureSession r8, y1.o r9, m3.d r10) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.c.e(android.view.ScrollCaptureSession, y1.o, m3.d):java.lang.Object");
    }

    public void onScrollCaptureEnd(Runnable runnable) {
        c4.i.b(this.f2901e, v1.f1502n, null, new b(runnable, null), 2, null);
    }

    public void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        j1.e.c(this.f2901e, cancellationSignal, new C0050c(scrollCaptureSession, rect, consumer, null));
    }

    public void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(q1.b(this.f2898b));
    }

    public void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f2902f.d();
        this.f2903g = 0;
        this.f2899c.a();
        runnable.run();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class e extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final e f2919n = new e();

        e() {
            super(1);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c(((Number) obj).longValue());
            return x.f2830a;
        }

        public final void c(long j5) {
        }
    }
}
