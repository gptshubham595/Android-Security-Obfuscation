package v;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3256a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3257b;

    /* renamed from: c, reason: collision with root package name */
    public int f3258c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f3259d;

    /* renamed from: e, reason: collision with root package name */
    public final i.v f3260e;

    /* renamed from: f, reason: collision with root package name */
    public final d3.l f3261f;

    public l1(int i4, ArrayList arrayList) {
        this.f3256a = arrayList;
        this.f3257b = i4;
        if (i4 < 0) {
            n1.a("Invalid start index");
        }
        this.f3259d = new ArrayList();
        i.v vVar = new i.v();
        int size = arrayList.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            q0 q0Var = (q0) this.f3256a.get(i6);
            int i7 = q0Var.f3325c;
            int i8 = q0Var.f3326d;
            vVar.g(i7, new k0(i6, i5, i8));
            i5 += i8;
        }
        this.f3260e = vVar;
        this.f3261f = a.a.x(new k1(this));
    }

    public final boolean a(int i4, int i5) {
        int i6;
        i.v vVar = this.f3260e;
        k0 k0Var = (k0) vVar.b(i4);
        if (k0Var == null) {
            return false;
        }
        int i7 = k0Var.f3244b;
        int i8 = i5 - k0Var.f3245c;
        k0Var.f3245c = i5;
        if (i8 == 0) {
            return true;
        }
        Object[] objArr = vVar.f1547c;
        long[] jArr = vVar.f1545a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i9 = 0;
        while (true) {
            long j4 = jArr[i9];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i9 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j4) < 128) {
                        k0 k0Var2 = (k0) objArr[(i9 << 3) + i11];
                        if (k0Var2.f3244b >= i7 && !k0Var2.equals(k0Var) && (i6 = k0Var2.f3244b + i8) >= 0) {
                            k0Var2.f3244b = i6;
                        }
                    }
                    j4 >>= 8;
                }
                if (i10 != 8) {
                    return true;
                }
            }
            if (i9 == length) {
                return true;
            }
            i9++;
        }
    }
}
