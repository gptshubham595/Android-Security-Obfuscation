package androidx.compose.foundation.text.modifiers;

import d1.u0;
import java.util.List;
import n1.d;
import n1.o2;
import p.g;
import p0.a1;
import q1.h;
import u3.l;
import v3.n;
import x1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class TextAnnotatedStringElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final d f127b;

    /* renamed from: c, reason: collision with root package name */
    private final o2 f128c;

    /* renamed from: d, reason: collision with root package name */
    private final h.b f129d;

    /* renamed from: e, reason: collision with root package name */
    private final l f130e;

    /* renamed from: f, reason: collision with root package name */
    private final int f131f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f132g;

    /* renamed from: h, reason: collision with root package name */
    private final int f133h;

    /* renamed from: i, reason: collision with root package name */
    private final int f134i;

    /* renamed from: j, reason: collision with root package name */
    private final List f135j;

    /* renamed from: k, reason: collision with root package name */
    private final l f136k;

    /* renamed from: l, reason: collision with root package name */
    private final g f137l;

    /* renamed from: m, reason: collision with root package name */
    private final l f138m;

    public /* synthetic */ TextAnnotatedStringElement(d dVar, o2 o2Var, h.b bVar, l lVar, int i5, boolean z4, int i6, int i7, List list, l lVar2, g gVar, a1 a1Var, l lVar3, v3.h hVar) {
        this(dVar, o2Var, bVar, lVar, i5, z4, i6, i7, list, lVar2, gVar, a1Var, lVar3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return n.a(null, null) && n.a(this.f127b, textAnnotatedStringElement.f127b) && n.a(this.f128c, textAnnotatedStringElement.f128c) && n.a(this.f135j, textAnnotatedStringElement.f135j) && n.a(this.f129d, textAnnotatedStringElement.f129d) && this.f130e == textAnnotatedStringElement.f130e && this.f138m == textAnnotatedStringElement.f138m && s.g(this.f131f, textAnnotatedStringElement.f131f) && this.f132g == textAnnotatedStringElement.f132g && this.f133h == textAnnotatedStringElement.f133h && this.f134i == textAnnotatedStringElement.f134i && this.f136k == textAnnotatedStringElement.f136k && n.a(this.f137l, textAnnotatedStringElement.f137l);
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b f() {
        return new b(this.f127b, this.f128c, this.f129d, this.f130e, this.f131f, this.f132g, this.f133h, this.f134i, this.f135j, this.f136k, this.f137l, null, this.f138m, null);
    }

    public int hashCode() {
        int iHashCode = ((((this.f127b.hashCode() * 31) + this.f128c.hashCode()) * 31) + this.f129d.hashCode()) * 31;
        l lVar = this.f130e;
        int iHashCode2 = (((((((((iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31) + s.h(this.f131f)) * 31) + Boolean.hashCode(this.f132g)) * 31) + this.f133h) * 31) + this.f134i) * 31;
        List list = this.f135j;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        l lVar2 = this.f136k;
        int iHashCode4 = (((iHashCode3 + (lVar2 != null ? lVar2.hashCode() : 0)) * 31) + 0) * 961;
        l lVar3 = this.f138m;
        return iHashCode4 + (lVar3 != null ? lVar3.hashCode() : 0);
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(b bVar) {
        bVar.D1(bVar.M1(null, this.f128c), bVar.O1(this.f127b), bVar.N1(this.f128c, this.f135j, this.f134i, this.f133h, this.f132g, this.f129d, this.f131f), bVar.L1(this.f130e, this.f136k, this.f137l, this.f138m));
    }

    private TextAnnotatedStringElement(d dVar, o2 o2Var, h.b bVar, l lVar, int i5, boolean z4, int i6, int i7, List list, l lVar2, g gVar, a1 a1Var, l lVar3) {
        this.f127b = dVar;
        this.f128c = o2Var;
        this.f129d = bVar;
        this.f130e = lVar;
        this.f131f = i5;
        this.f132g = z4;
        this.f133h = i6;
        this.f134i = i7;
        this.f135j = list;
        this.f136k = lVar2;
        this.f137l = gVar;
        this.f138m = lVar3;
    }
}
