package androidx.lifecycle;

import androidx.lifecycle.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f implements m {

    /* renamed from: m, reason: collision with root package name */
    private final e f1100m;

    /* renamed from: n, reason: collision with root package name */
    private final m f1101n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1102a;

        static {
            int[] iArr = new int[k.a.values().length];
            try {
                iArr[k.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[k.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[k.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[k.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[k.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f1102a = iArr;
        }
    }

    public f(e eVar, m mVar) {
        v3.n.e(eVar, "defaultLifecycleObserver");
        this.f1100m = eVar;
        this.f1101n = mVar;
    }

    @Override // androidx.lifecycle.m
    public void n(o oVar, k.a aVar) {
        v3.n.e(oVar, "source");
        v3.n.e(aVar, "event");
        switch (a.f1102a[aVar.ordinal()]) {
            case 1:
                this.f1100m.i(oVar);
                break;
            case 2:
                this.f1100m.u(oVar);
                break;
            case 3:
                this.f1100m.f(oVar);
                break;
            case 4:
                this.f1100m.q(oVar);
                break;
            case 5:
                this.f1100m.H(oVar);
                break;
            case 6:
                this.f1100m.g(oVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new i3.l();
        }
        m mVar = this.f1101n;
        if (mVar != null) {
            mVar.n(oVar, aVar);
        }
    }
}
