package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final float f3530b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f3531c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f3532d;

    /* renamed from: a, reason: collision with root package name */
    public final float f3533a;

    static {
        a(0.0f);
        a(0.5f);
        f3530b = 0.5f;
        a(-1.0f);
        f3531c = -1.0f;
        a(1.0f);
        f3532d = 1.0f;
    }

    public static void a(float f4) {
        if ((0.0f > f4 || f4 > 1.0f) && f4 != -1.0f) {
            q1.a.b("topRatio should be in [0..1] range or -1");
        }
    }

    public static String b(float f4) {
        if (f4 == 0.0f) {
            return "LineHeightStyle.Alignment.Top";
        }
        if (f4 == f3530b) {
            return "LineHeightStyle.Alignment.Center";
        }
        if (f4 == f3531c) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        if (f4 == f3532d) {
            return "LineHeightStyle.Alignment.Bottom";
        }
        return "LineHeightStyle.Alignment(topPercentage = " + f4 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return Float.compare(this.f3533a, ((f) obj).f3533a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3533a);
    }

    public final String toString() {
        return b(this.f3533a);
    }
}
