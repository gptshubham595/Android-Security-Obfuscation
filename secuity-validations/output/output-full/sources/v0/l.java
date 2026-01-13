package v0;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final long f3501a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3502b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3503c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3504d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f3505e;

    /* renamed from: f, reason: collision with root package name */
    public final float f3506f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3507g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3508h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f3509i;

    /* renamed from: j, reason: collision with root package name */
    public final long f3510j;

    /* renamed from: k, reason: collision with root package name */
    public final long f3511k;

    public l(long j4, long j5, long j6, long j7, boolean z4, float f4, int i4, boolean z5, ArrayList arrayList, long j8, long j9) {
        this.f3501a = j4;
        this.f3502b = j5;
        this.f3503c = j6;
        this.f3504d = j7;
        this.f3505e = z4;
        this.f3506f = f4;
        this.f3507g = i4;
        this.f3508h = z5;
        this.f3509i = arrayList;
        this.f3510j = j8;
        this.f3511k = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return o1.b.i(this.f3501a, lVar.f3501a) && this.f3502b == lVar.f3502b && m0.b.a(this.f3503c, lVar.f3503c) && m0.b.a(this.f3504d, lVar.f3504d) && this.f3505e == lVar.f3505e && Float.compare(this.f3506f, lVar.f3506f) == 0 && this.f3507g == lVar.f3507g && this.f3508h == lVar.f3508h && this.f3509i.equals(lVar.f3509i) && m0.b.a(this.f3510j, lVar.f3510j) && m0.b.a(this.f3511k, lVar.f3511k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f3511k) + b1.c.c((this.f3509i.hashCode() + ((Boolean.hashCode(this.f3508h) + b1.c.b(this.f3507g, b1.c.a(this.f3506f, (Boolean.hashCode(this.f3505e) + b1.c.c(b1.c.c(b1.c.c(Long.hashCode(this.f3501a) * 31, 31, this.f3502b), 31, this.f3503c), 31, this.f3504d)) * 31, 31), 31)) * 31)) * 31, 31, this.f3510j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) ("PointerId(value=" + this.f3501a + ')'));
        sb.append(", uptime=");
        sb.append(this.f3502b);
        sb.append(", positionOnScreen=");
        sb.append((Object) m0.b.d(this.f3503c));
        sb.append(", position=");
        sb.append((Object) m0.b.d(this.f3504d));
        sb.append(", down=");
        sb.append(this.f3505e);
        sb.append(", pressure=");
        sb.append(this.f3506f);
        sb.append(", type=");
        int i4 = this.f3507g;
        sb.append((Object) (i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", activeHover=");
        sb.append(this.f3508h);
        sb.append(", historical=");
        sb.append(this.f3509i);
        sb.append(", scrollDelta=");
        sb.append((Object) m0.b.d(this.f3510j));
        sb.append(", originalEventPosition=");
        sb.append((Object) m0.b.d(this.f3511k));
        sb.append(')');
        return sb.toString();
    }
}
