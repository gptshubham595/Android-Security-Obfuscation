package z0;

import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3930a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f3931b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f3932c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f3934e;

    public /* synthetic */ r(a0 a0Var, v vVar, int i4, a0 a0Var2, int i5) {
        this.f3930a = i5;
        this.f3932c = vVar;
        this.f3933d = i4;
        this.f3934e = a0Var2;
        this.f3931b = a0Var;
    }

    @Override // z0.a0
    public final Map a() {
        switch (this.f3930a) {
        }
        return this.f3931b.a();
    }

    @Override // z0.a0
    public final void b() {
        switch (this.f3930a) {
            case 0:
                int i4 = this.f3933d;
                v vVar = this.f3932c;
                vVar.f3953g = i4;
                this.f3934e.b();
                i.f0 f0Var = vVar.f3960n;
                long[] jArr = f0Var.f1499a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr[i5];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((255 & j4) < 128) {
                                    int i8 = (i5 << 3) + i7;
                                    Object obj = f0Var.f1500b[i8];
                                    j0 j0Var = (j0) f0Var.f1501c[i8];
                                    int i9 = vVar.f3961o.i(obj);
                                    if (i9 < 0 || i9 >= vVar.f3953g) {
                                        j0Var.a();
                                        f0Var.k(i8);
                                    }
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                        }
                        if (i5 == length) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                break;
            default:
                int i10 = this.f3933d;
                v vVar2 = this.f3932c;
                vVar2.f3952f = i10;
                this.f3934e.b();
                vVar2.c(vVar2.f3952f);
                break;
        }
    }

    @Override // z0.a0
    public final int c() {
        switch (this.f3930a) {
        }
        return this.f3931b.c();
    }

    @Override // z0.a0
    public final int d() {
        switch (this.f3930a) {
        }
        return this.f3931b.d();
    }

    @Override // z0.a0
    public final o3.c e() {
        switch (this.f3930a) {
        }
        return this.f3931b.e();
    }
}
