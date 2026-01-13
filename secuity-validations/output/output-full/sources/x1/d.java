package x1;

import java.util.Arrays;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f3750a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f3751b;

    public d(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f3750a = fArr;
        this.f3751b = fArr2;
    }

    @Override // x1.a
    public final float a(float f4) {
        return c.a(f4, this.f3751b, this.f3750a);
    }

    @Override // x1.a
    public final float b(float f4) {
        return c.a(f4, this.f3750a, this.f3751b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Arrays.equals(this.f3750a, dVar.f3750a) && Arrays.equals(this.f3751b, dVar.f3751b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3751b) + (Arrays.hashCode(this.f3750a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f3750a);
        g.d(string, "toString(...)");
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.f3751b);
        g.d(string2, "toString(...)");
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}
