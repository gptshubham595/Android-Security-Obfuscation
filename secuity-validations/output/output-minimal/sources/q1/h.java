package q1;

import v.t4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: b, reason: collision with root package name */
    public static final a f4278b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final d0 f4279c = new f();

    /* renamed from: d, reason: collision with root package name */
    private static final u f4280d = new u("sans-serif", "FontFamily.SansSerif");

    /* renamed from: e, reason: collision with root package name */
    private static final u f4281e = new u("serif", "FontFamily.Serif");

    /* renamed from: f, reason: collision with root package name */
    private static final u f4282f = new u("monospace", "FontFamily.Monospace");

    /* renamed from: g, reason: collision with root package name */
    private static final u f4283g = new u("cursive", "FontFamily.Cursive");

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4284a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final d0 a() {
            return h.f4279c;
        }

        public final u b() {
            return h.f4280d;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface b {
        static /* synthetic */ t4 a(b bVar, h hVar, r rVar, int i5, int i6, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ");
            }
            if ((i7 & 1) != 0) {
                hVar = null;
            }
            if ((i7 & 2) != 0) {
                rVar = r.f4314n.c();
            }
            if ((i7 & 4) != 0) {
                i5 = p.f4304b.b();
            }
            if ((i7 & 8) != 0) {
                i6 = q.f4308b.a();
            }
            return bVar.b(hVar, rVar, i5, i6);
        }

        t4 b(h hVar, r rVar, int i5, int i6);
    }

    public /* synthetic */ h(boolean z4, v3.h hVar) {
        this(z4);
    }

    private h(boolean z4) {
        this.f4284a = z4;
    }
}
