package v0;

import e3.u;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f3483a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3484b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3485c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3486d;

    /* renamed from: e, reason: collision with root package name */
    public final float f3487e;

    /* renamed from: f, reason: collision with root package name */
    public final long f3488f;

    /* renamed from: g, reason: collision with root package name */
    public final long f3489g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3490h;

    /* renamed from: i, reason: collision with root package name */
    public final int f3491i;

    /* renamed from: j, reason: collision with root package name */
    public final long f3492j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f3493k;

    /* renamed from: l, reason: collision with root package name */
    public final long f3494l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3495m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f3496n;

    /* renamed from: o, reason: collision with root package name */
    public j f3497o;

    public j(long j4, long j5, long j6, boolean z4, float f4, long j7, long j8, boolean z5, boolean z6, int i4, long j9) {
        this.f3483a = j4;
        this.f3484b = j5;
        this.f3485c = j6;
        this.f3486d = z4;
        this.f3487e = f4;
        this.f3488f = j7;
        this.f3489g = j8;
        this.f3490h = z5;
        this.f3491i = i4;
        this.f3492j = j9;
        this.f3494l = 0L;
        this.f3495m = z6;
        this.f3496n = z6;
    }

    public final boolean a() {
        j jVar = this.f3497o;
        return jVar != null ? jVar.a() : this.f3495m || this.f3496n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) ("PointerId(value=" + this.f3483a + ')'));
        sb.append(", uptimeMillis=");
        sb.append(this.f3484b);
        sb.append(", position=");
        sb.append((Object) m0.b.d(this.f3485c));
        sb.append(", pressed=");
        sb.append(this.f3486d);
        sb.append(", pressure=");
        sb.append(this.f3487e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f3488f);
        sb.append(", previousPosition=");
        sb.append((Object) m0.b.d(this.f3489g));
        sb.append(", previousPressed=");
        sb.append(this.f3490h);
        sb.append(", isConsumed=");
        sb.append(a());
        sb.append(", type=");
        int i4 = this.f3491i;
        sb.append((Object) (i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb.append(", historical=");
        Object obj = this.f3493k;
        if (obj == null) {
            obj = u.f1130d;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) m0.b.d(this.f3492j));
        sb.append(')');
        return sb.toString();
    }

    public j(long j4, long j5, long j6, boolean z4, float f4, long j7, long j8, boolean z5, int i4, ArrayList arrayList, long j9, long j10) {
        this(j4, j5, j6, z4, f4, j7, j8, z5, false, i4, j9);
        this.f3493k = arrayList;
        this.f3494l = j10;
    }
}
