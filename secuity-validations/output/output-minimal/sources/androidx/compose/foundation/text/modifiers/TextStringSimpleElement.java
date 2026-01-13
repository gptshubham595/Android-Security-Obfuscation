package androidx.compose.foundation.text.modifiers;

import d1.u0;
import n1.o2;
import p.i;
import p0.a1;
import q1.h;
import v3.n;
import x1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class TextStringSimpleElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final String f139b;

    /* renamed from: c, reason: collision with root package name */
    private final o2 f140c;

    /* renamed from: d, reason: collision with root package name */
    private final h.b f141d;

    /* renamed from: e, reason: collision with root package name */
    private final int f142e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f143f;

    /* renamed from: g, reason: collision with root package name */
    private final int f144g;

    /* renamed from: h, reason: collision with root package name */
    private final int f145h;

    public /* synthetic */ TextStringSimpleElement(String str, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7, a1 a1Var, v3.h hVar) {
        this(str, o2Var, bVar, i5, z4, i6, i7, a1Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return n.a(null, null) && n.a(this.f139b, textStringSimpleElement.f139b) && n.a(this.f140c, textStringSimpleElement.f140c) && n.a(this.f141d, textStringSimpleElement.f141d) && s.g(this.f142e, textStringSimpleElement.f142e) && this.f143f == textStringSimpleElement.f143f && this.f144g == textStringSimpleElement.f144g && this.f145h == textStringSimpleElement.f145h;
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public i f() {
        return new i(this.f139b, this.f140c, this.f141d, this.f142e, this.f143f, this.f144g, this.f145h, null, null);
    }

    public int hashCode() {
        return ((((((((((((this.f139b.hashCode() * 31) + this.f140c.hashCode()) * 31) + this.f141d.hashCode()) * 31) + s.h(this.f142e)) * 31) + Boolean.hashCode(this.f143f)) * 31) + this.f144g) * 31) + this.f145h) * 31;
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(i iVar) {
        iVar.E1(iVar.J1(null, this.f140c), iVar.L1(this.f139b), iVar.K1(this.f140c, this.f145h, this.f144g, this.f143f, this.f141d, this.f142e));
    }

    private TextStringSimpleElement(String str, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7, a1 a1Var) {
        this.f139b = str;
        this.f140c = o2Var;
        this.f141d = bVar;
        this.f142e = i5;
        this.f143f = z4;
        this.f144g = i6;
        this.f145h = i7;
    }
}
