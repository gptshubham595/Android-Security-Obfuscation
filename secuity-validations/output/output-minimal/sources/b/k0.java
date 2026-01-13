package b;

import android.content.res.Resources;
import b.k0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a f1278e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f1279a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1280b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1281c;

    /* renamed from: d, reason: collision with root package name */
    private final u3.l f1282d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public static /* synthetic */ k0 c(a aVar, int i5, int i6, u3.l lVar, int i7, Object obj) {
            if ((i7 & 4) != 0) {
                lVar = new u3.l() { // from class: b.j0
                    @Override // u3.l
                    public final Object i(Object obj2) {
                        return Boolean.valueOf(k0.a.d((Resources) obj2));
                    }
                };
            }
            return aVar.b(i5, i6, lVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean d(Resources resources) {
            v3.n.e(resources, "resources");
            return (resources.getConfiguration().uiMode & 48) == 32;
        }

        public final k0 b(int i5, int i6, u3.l lVar) {
            v3.n.e(lVar, "detectDarkMode");
            return new k0(i5, i6, 0, lVar, null);
        }

        private a() {
        }
    }

    public /* synthetic */ k0(int i5, int i6, int i7, u3.l lVar, v3.h hVar) {
        this(i5, i6, i7, lVar);
    }

    public final int a() {
        return this.f1280b;
    }

    public final u3.l b() {
        return this.f1282d;
    }

    public final int c() {
        return this.f1281c;
    }

    public final int d(boolean z4) {
        return z4 ? this.f1280b : this.f1279a;
    }

    public final int e(boolean z4) {
        if (this.f1281c == 0) {
            return 0;
        }
        return z4 ? this.f1280b : this.f1279a;
    }

    private k0(int i5, int i6, int i7, u3.l lVar) {
        this.f1279a = i5;
        this.f1280b = i6;
        this.f1281c = i7;
        this.f1282d = lVar;
    }
}
