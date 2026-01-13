package m;

import b1.r0;
import java.util.HashMap;
import java.util.List;
import z0.c0;
import z0.d0;
import z0.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0[] f2074e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f2075f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f2076g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p3.m f2077h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p3.m f2078i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f f2079j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d0[] d0VarArr, List list, r0 r0Var, p3.m mVar, p3.m mVar2, f fVar) {
        super(1);
        this.f2074e = d0VarArr;
        this.f2075f = list;
        this.f2076g = r0Var;
        this.f2077h = mVar;
        this.f2078i = mVar2;
        this.f2079j = fVar;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        c0 c0Var = (c0) obj;
        d0[] d0VarArr = this.f2074e;
        int length = d0VarArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            d0 d0Var = d0VarArr[i4];
            int i6 = i5 + 1;
            p3.g.c(d0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            y yVar = (y) this.f2075f.get(i5);
            w1.i layoutDirection = this.f2076g.getLayoutDirection();
            int i7 = this.f2077h.f2529d;
            int i8 = this.f2078i.f2529d;
            h0.e eVar = this.f2079j.f2080a;
            HashMap map = b.f2066a;
            yVar.n();
            c0.j(c0Var, d0Var, eVar.a(o1.b.b(d0Var.f3853d, d0Var.f3854e), o1.b.b(i7, i8), layoutDirection));
            i4++;
            i5 = i6;
        }
        return d3.n.f1059a;
    }
}
