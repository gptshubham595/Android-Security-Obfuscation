package w;

import v.a2;
import v.f2;
import v.r1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r extends i0 {

    /* renamed from: d, reason: collision with root package name */
    public static final r f3615d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f3616e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f3617f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f3618g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3619c;

    static {
        int i4 = 1;
        f3615d = new r(i4, 2, 0);
        int i5 = 1;
        f3616e = new r(i5, i5, 1);
        f3617f = new r(i4, 2, 2);
        int i6 = 1;
        f3618g = new r(i6, i6, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i4, int i5, int i6) {
        super(i4, i5);
        this.f3619c = i6;
    }

    @Override // w.i0
    public final void a(k0 k0Var, v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var) {
        switch (this.f3619c) {
            case 0:
                Object objA = ((o3.a) k0Var.b(0)).a();
                v.a aVar = (v.a) k0Var.b(1);
                int iA = k0Var.a(0);
                aVar.getClass();
                f2Var.T(f2Var.c(aVar), objA);
                cVar.f(iA, objA);
                cVar.c(objA);
                break;
            case 1:
                v.a aVar2 = (v.a) k0Var.b(0);
                int iA2 = k0Var.a(0);
                cVar.e();
                aVar2.getClass();
                cVar.b(iA2, f2Var.C(f2Var.c(aVar2)));
                break;
            case 2:
                Object objB = k0Var.b(0);
                v.a aVar3 = (v.a) k0Var.b(1);
                int iA3 = k0Var.a(0);
                if (objB instanceof a2) {
                    a2 a2Var = (a2) objB;
                    lVar.f1038e.b(a2Var);
                    lVar.f1037d.a(a2Var);
                }
                Object objJ = f2Var.J(f2Var.c(aVar3), iA3, objB);
                if (!(objJ instanceof a2)) {
                    if (objJ instanceof r1) {
                        ((r1) objJ).d();
                        break;
                    }
                } else {
                    lVar.d((a2) objJ);
                    break;
                }
                break;
            default:
                Object objB2 = k0Var.b(0);
                int iA4 = k0Var.a(0);
                if (objB2 instanceof a2) {
                    a2 a2Var2 = (a2) objB2;
                    lVar.f1038e.b(a2Var2);
                    lVar.f1037d.a(a2Var2);
                }
                Object objJ2 = f2Var.J(f2Var.f3216t, iA4, objB2);
                if (!(objJ2 instanceof a2)) {
                    if (objJ2 instanceof r1) {
                        ((r1) objJ2).d();
                        break;
                    }
                } else {
                    lVar.d((a2) objJ2);
                    break;
                }
                break;
        }
    }

    @Override // w.i0
    public v.a b(k0 k0Var) {
        switch (this.f3619c) {
            case 0:
                return (v.a) k0Var.b(1);
            case 1:
                return (v.a) k0Var.b(0);
            default:
                return super.b(k0Var);
        }
    }
}
