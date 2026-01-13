package androidx.compose.foundation.layout;

import d1.u0;
import m.g;
import v3.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class FillElement extends u0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a f82e = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final g f83b;

    /* renamed from: c, reason: collision with root package name */
    private final float f84c;

    /* renamed from: d, reason: collision with root package name */
    private final String f85d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(h hVar) {
            this();
        }

        public final FillElement a(float f5) {
            return new FillElement(g.Vertical, f5, "fillMaxHeight");
        }

        public final FillElement b(float f5) {
            return new FillElement(g.Both, f5, "fillMaxSize");
        }

        public final FillElement c(float f5) {
            return new FillElement(g.Horizontal, f5, "fillMaxWidth");
        }

        private a() {
        }
    }

    public FillElement(g gVar, float f5, String str) {
        this.f83b = gVar;
        this.f84c = f5;
        this.f85d = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f83b == fillElement.f83b && this.f84c == fillElement.f84c;
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public androidx.compose.foundation.layout.a f() {
        return new androidx.compose.foundation.layout.a(this.f83b, this.f84c);
    }

    public int hashCode() {
        return (this.f83b.hashCode() * 31) + Float.hashCode(this.f84c);
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(androidx.compose.foundation.layout.a aVar) {
        aVar.w1(this.f83b);
        aVar.x1(this.f84c);
    }
}
