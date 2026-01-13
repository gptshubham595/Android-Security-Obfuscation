package v;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k1 implements o3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f3246d;

    public k1(l1 l1Var) {
        this.f3246d = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o3.a
    public final Object a() {
        ArrayList arrayList = this.f3246d.f3256a;
        i.f0 f0Var = new i.f0(arrayList.size());
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            q0 q0Var = (q0) arrayList.get(i4);
            Object obj = q0Var.f3324b;
            int i5 = q0Var.f3323a;
            Object p0Var = obj != null ? new p0(Integer.valueOf(i5), q0Var.f3324b) : Integer.valueOf(i5);
            int iF = f0Var.f(p0Var);
            boolean z4 = iF < 0;
            Object obj2 = z4 ? null : f0Var.f1501c[iF];
            if (obj2 != null) {
                if (obj2 instanceof i.b0) {
                    i.b0 b0Var = (i.b0) obj2;
                    b0Var.a(q0Var);
                    q0Var = b0Var;
                } else {
                    Object[] objArr = i.k0.f1543a;
                    i.b0 b0Var2 = new i.b0(2);
                    b0Var2.a(obj2);
                    b0Var2.a(q0Var);
                    q0Var = b0Var2;
                }
            }
            if (z4) {
                int i6 = ~iF;
                f0Var.f1500b[i6] = p0Var;
                f0Var.f1501c[i6] = q0Var;
            } else {
                f0Var.f1501c[iF] = q0Var;
            }
        }
        return new x.a(f0Var);
    }
}
