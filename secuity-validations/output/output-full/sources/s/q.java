package s;

import java.util.ArrayList;
import z0.m0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2791e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2792f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2793g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2794h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f2795i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2796j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2797k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ m.s f2798l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m0 f2799m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2800n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2801o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Integer f2802p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ ArrayList f2803q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Integer f2804r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, i iVar, int i4, int i5, m.s sVar, m0 m0Var, int i6, int i7, Integer num, ArrayList arrayList5, Integer num2) {
        super(1);
        this.f2791e = arrayList;
        this.f2792f = arrayList2;
        this.f2793g = arrayList3;
        this.f2794h = arrayList4;
        this.f2795i = iVar;
        this.f2796j = i4;
        this.f2797k = i5;
        this.f2798l = sVar;
        this.f2799m = m0Var;
        this.f2800n = i6;
        this.f2801o = i7;
        this.f2802p = num;
        this.f2803q = arrayList5;
        this.f2804r = num2;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        int i4;
        z0.c0 c0Var = (z0.c0) obj;
        ArrayList arrayList = this.f2791e;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            z0.c0.h(c0Var, (z0.d0) arrayList.get(i5), 0, 0);
        }
        ArrayList arrayList2 = this.f2792f;
        int size2 = arrayList2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            z0.c0.h(c0Var, (z0.d0) arrayList2.get(i6), 0, 0);
        }
        ArrayList arrayList3 = this.f2793g;
        int size3 = arrayList3.size();
        int i7 = 0;
        while (true) {
            i4 = this.f2800n;
            if (i7 >= size3) {
                break;
            }
            z0.d0 d0Var = (z0.d0) arrayList3.get(i7);
            int i8 = (this.f2796j - this.f2797k) / 2;
            m0 m0Var = this.f2799m;
            z0.c0.h(c0Var, d0Var, this.f2798l.d(m0Var, m0Var.getLayoutDirection()) + i8, i4 - this.f2801o);
            i7++;
        }
        ArrayList arrayList4 = this.f2794h;
        int size4 = arrayList4.size();
        for (int i9 = 0; i9 < size4; i9++) {
            z0.d0 d0Var2 = (z0.d0) arrayList4.get(i9);
            Integer num = this.f2802p;
            z0.c0.h(c0Var, d0Var2, 0, i4 - (num != null ? num.intValue() : 0));
        }
        i iVar = this.f2795i;
        if (iVar != null) {
            ArrayList arrayList5 = this.f2803q;
            int size5 = arrayList5.size();
            for (int i10 = 0; i10 < size5; i10++) {
                z0.d0 d0Var3 = (z0.d0) arrayList5.get(i10);
                int i11 = iVar.f2763a;
                Integer num2 = this.f2804r;
                p3.g.b(num2);
                z0.c0.h(c0Var, d0Var3, i11, i4 - num2.intValue());
            }
        }
        return d3.n.f1059a;
    }
}
