package r;

import v.y0;
import w1.f;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final y0 f2644a;

    public b(y0 y0Var) {
        this.f2644a = y0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return f.a(Float.NaN, Float.NaN) && this.f2644a.equals(((b) obj).f2644a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2644a.hashCode() + b1.c.a(Float.NaN, Boolean.hashCode(true) * 31, 31);
    }
}
