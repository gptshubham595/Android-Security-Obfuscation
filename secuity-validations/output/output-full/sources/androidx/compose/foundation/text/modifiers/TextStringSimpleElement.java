package androidx.compose.foundation.text.modifiers;

import b1.b1;
import b1.c;
import h0.l;
import l1.g0;
import o1.e;
import p.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class TextStringSimpleElement extends b1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f129a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f130b;

    /* renamed from: c, reason: collision with root package name */
    public final e f131c;

    /* renamed from: d, reason: collision with root package name */
    public final int f132d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f133e;

    /* renamed from: f, reason: collision with root package name */
    public final int f134f;

    /* renamed from: g, reason: collision with root package name */
    public final int f135g;

    public TextStringSimpleElement(String str, g0 g0Var, e eVar, int i4, boolean z4, int i5, int i6) {
        this.f129a = str;
        this.f130b = g0Var;
        this.f131c = eVar;
        this.f132d = i4;
        this.f133e = z4;
        this.f134f = i5;
        this.f135g = i6;
    }

    @Override // b1.b1
    public final l d() {
        g gVar = new g();
        gVar.f2483r = this.f129a;
        gVar.f2484s = this.f130b;
        gVar.f2485t = this.f131c;
        gVar.f2486u = this.f132d;
        gVar.f2487v = this.f133e;
        gVar.f2488w = this.f134f;
        gVar.f2489x = this.f135g;
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // b1.b1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(h0.l r12) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleElement.e(h0.l):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return p3.g.a(this.f129a, textStringSimpleElement.f129a) && p3.g.a(this.f130b, textStringSimpleElement.f130b) && p3.g.a(this.f131c, textStringSimpleElement.f131c) && this.f132d == textStringSimpleElement.f132d && this.f133e == textStringSimpleElement.f133e && this.f134f == textStringSimpleElement.f134f && this.f135g == textStringSimpleElement.f135g;
    }

    public final int hashCode() {
        return (((((Boolean.hashCode(this.f133e) + c.b(this.f132d, (this.f131c.hashCode() + ((this.f130b.hashCode() + (this.f129a.hashCode() * 31)) * 31)) * 31, 31)) * 31) + this.f134f) * 31) + this.f135g) * 31;
    }
}
