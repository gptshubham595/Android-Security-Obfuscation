package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final o1 f3290a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3291b;

    /* renamed from: c, reason: collision with root package name */
    public final k2 f3292c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3293d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f3294e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3295f = true;

    public p1(o1 o1Var, Object obj, boolean z4, k2 k2Var, boolean z5) {
        this.f3290a = o1Var;
        this.f3291b = z4;
        this.f3292c = k2Var;
        this.f3293d = z5;
        this.f3294e = obj;
    }

    public final Object a() {
        if (this.f3291b) {
            return null;
        }
        Object obj = this.f3294e;
        if (obj != null) {
            return obj;
        }
        s.d("Unexpected form of a provided value");
        throw new d3.d();
    }
}
