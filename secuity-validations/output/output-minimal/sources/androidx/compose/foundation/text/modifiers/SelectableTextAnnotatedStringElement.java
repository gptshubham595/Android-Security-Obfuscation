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
public final class SelectableTextAnnotatedStringElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final d f116b;

    /* renamed from: c, reason: collision with root package name */
    private final o2 f117c;

    /* renamed from: d, reason: collision with root package name */
    private final h.b f118d;

    /* renamed from: e, reason: collision with root package name */
    private final l f119e;

    /* renamed from: f, reason: collision with root package name */
    private final int f120f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f121g;

    /* renamed from: h, reason: collision with root package name */
    private final int f122h;

    /* renamed from: i, reason: collision with root package name */
    private final int f123i;

    /* renamed from: j, reason: collision with root package name */
    private final List f124j;

    /* renamed from: k, reason: collision with root package name */
    private final l f125k;

    /* renamed from: l, reason: collision with root package name */
    private final g f126l;

    public /* synthetic */ SelectableTextAnnotatedStringElement(d dVar, o2 o2Var, h.b bVar, l lVar, int i5, boolean z4, int i6, int i7, List list, l lVar2, g gVar, a1 a1Var, v3.h hVar) {
        this(dVar, o2Var, bVar, lVar, i5, z4, i6, i7, list, lVar2, gVar, a1Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        return n.a(null, null) && n.a(this.f116b, selectableTextAnnotatedStringElement.f116b) && n.a(this.f117c, selectableTextAnnotatedStringElement.f117c) && n.a(this.f124j, selectableTextAnnotatedStringElement.f124j) && n.a(this.f118d, selectableTextAnnotatedStringElement.f118d) && this.f119e == selectableTextAnnotatedStringElement.f119e && s.g(this.f120f, selectableTextAnnotatedStringElement.f120f) && this.f121g == selectableTextAnnotatedStringElement.f121g && this.f122h == selectableTextAnnotatedStringElement.f122h && this.f123i == selectableTextAnnotatedStringElement.f123i && this.f125k == selectableTextAnnotatedStringElement.f125k && n.a(this.f126l, selectableTextAnnotatedStringElement.f126l);
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public a f() {
        return new a(this.f116b, this.f117c, this.f118d, this.f119e, this.f120f, this.f121g, this.f122h, this.f123i, this.f124j, this.f125k, this.f126l, null, null, 4096, null);
    }

    public int hashCode() {
        int iHashCode = ((((this.f116b.hashCode() * 31) + this.f117c.hashCode()) * 31) + this.f118d.hashCode()) * 31;
        l lVar = this.f119e;
        int iHashCode2 = (((((((((iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31) + s.h(this.f120f)) * 31) + Boolean.hashCode(this.f121g)) * 31) + this.f122h) * 31) + this.f123i) * 31;
        List list = this.f124j;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        l lVar2 = this.f125k;
        return (((iHashCode3 + (lVar2 != null ? lVar2.hashCode() : 0)) * 31) + 0) * 31;
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(a aVar) {
        aVar.B1(this.f116b, this.f117c, this.f124j, this.f123i, this.f122h, this.f121g, this.f118d, this.f120f, this.f119e, this.f125k, this.f126l, null);
    }

    public String toString() {
        return "SelectableTextAnnotatedStringElement(text=" + ((Object) this.f116b) + ", style=" + this.f117c + ", fontFamilyResolver=" + this.f118d + ", onTextLayout=" + this.f119e + ", overflow=" + ((Object) s.i(this.f120f)) + ", softWrap=" + this.f121g + ", maxLines=" + this.f122h + ", minLines=" + this.f123i + ", placeholders=" + this.f124j + ", onPlaceholderLayout=" + this.f125k + ", selectionController=" + this.f126l + ", color=" + ((Object) null) + ')';
    }

    private SelectableTextAnnotatedStringElement(d dVar, o2 o2Var, h.b bVar, l lVar, int i5, boolean z4, int i6, int i7, List list, l lVar2, g gVar, a1 a1Var) {
        this.f116b = dVar;
        this.f117c = o2Var;
        this.f118d = bVar;
        this.f119e = lVar;
        this.f120f = i5;
        this.f121g = z4;
        this.f122h = i6;
        this.f123i = i7;
        this.f124j = list;
        this.f125k = lVar2;
        this.f126l = gVar;
    }
}
