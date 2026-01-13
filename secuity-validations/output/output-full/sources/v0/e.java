package v0;

import b1.d1;
import i.b0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final x.e f3475a = new x.e(new d[16]);

    /* renamed from: b, reason: collision with root package name */
    public final b0 f3476b = new b0(10);

    public boolean a(i.p pVar, z0.m mVar, d1 d1Var, boolean z4) {
        x.e eVar = this.f3475a;
        Object[] objArr = eVar.f3741d;
        int i4 = eVar.f3743f;
        boolean z5 = false;
        for (int i5 = 0; i5 < i4; i5++) {
            z5 = ((d) objArr[i5]).a(pVar, mVar, d1Var, z4) || z5;
        }
        return z5;
    }

    public void b(d1 d1Var) {
        x.e eVar = this.f3475a;
        int i4 = eVar.f3743f;
        while (true) {
            i4--;
            if (-1 >= i4) {
                return;
            }
            if (((d) eVar.f3741d[i4]).f3468d.f23a == 0) {
                eVar.k(i4);
            }
        }
    }
}
