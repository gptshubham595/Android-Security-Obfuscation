package androidx.compose.ui.layout;

import androidx.compose.ui.layout.c;
import androidx.compose.ui.layout.x;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class d implements n {

    /* renamed from: b, reason: collision with root package name */
    private final n[] f326b;

    /* renamed from: c, reason: collision with root package name */
    private final x f327c;

    /* renamed from: d, reason: collision with root package name */
    private final c f328d;

    /* renamed from: e, reason: collision with root package name */
    private final x f329e;

    /* renamed from: f, reason: collision with root package name */
    private final c f330f;

    public d(n[] nVarArr) {
        this.f326b = nVarArr;
        x.a aVar = x.f441b;
        int length = nVarArr.length;
        x[] xVarArr = new x[length];
        for (int i5 = 0; i5 < length; i5++) {
            xVarArr[i5] = this.f326b[i5].a();
        }
        this.f327c = aVar.b(xVarArr);
        c.a aVar2 = c.f323b;
        int length2 = this.f326b.length;
        c[] cVarArr = new c[length2];
        for (int i6 = 0; i6 < length2; i6++) {
            cVarArr[i6] = this.f326b[i6].d();
        }
        this.f328d = aVar2.a(cVarArr);
        x.a aVar3 = x.f441b;
        int length3 = this.f326b.length;
        x[] xVarArr2 = new x[length3];
        for (int i7 = 0; i7 < length3; i7++) {
            xVarArr2[i7] = this.f326b[i7].c();
        }
        this.f329e = aVar3.c(xVarArr2);
        c.a aVar4 = c.f323b;
        int length4 = this.f326b.length;
        c[] cVarArr2 = new c[length4];
        for (int i8 = 0; i8 < length4; i8++) {
            cVarArr2[i8] = this.f326b[i8].b();
        }
        this.f330f = aVar4.b(cVarArr2);
    }

    @Override // androidx.compose.ui.layout.n
    public x a() {
        return this.f327c;
    }

    @Override // androidx.compose.ui.layout.n
    public c b() {
        return this.f330f;
    }

    @Override // androidx.compose.ui.layout.n
    public x c() {
        return this.f329e;
    }

    @Override // androidx.compose.ui.layout.n
    public c d() {
        return this.f328d;
    }

    public String toString() {
        return j3.k.G(this.f326b, null, "innermostOf(", ")", 0, null, null, 57, null);
    }
}
