package l1;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f1950a;

    /* renamed from: b, reason: collision with root package name */
    public final f0.k f1951b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1952c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1953d;

    /* renamed from: e, reason: collision with root package name */
    public final float f1954e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f1955f;

    public d0(c0 c0Var, f0.k kVar, long j4) {
        this.f1950a = c0Var;
        this.f1951b = kVar;
        this.f1952c = j4;
        ArrayList arrayList = (ArrayList) kVar.f1190e;
        float fC = 0.0f;
        this.f1953d = arrayList.isEmpty() ? 0.0f : ((n) arrayList.get(0)).f1993a.f1927d.c(0);
        if (!arrayList.isEmpty()) {
            n nVar = (n) e3.m.d0(arrayList);
            fC = nVar.f1993a.f1927d.c(r4.f2173f - 1) + nVar.f1998f;
        }
        this.f1954e = fC;
        this.f1955f = (ArrayList) kVar.f1189d;
    }

    public final int a(int i4) {
        f0.k kVar = this.f1951b;
        ArrayList arrayList = (ArrayList) kVar.f1190e;
        n nVar = (n) arrayList.get(i4 >= ((e) ((m) kVar.f1188c).f1989b).f1957e.length() ? e3.n.S(arrayList) : i4 < 0 ? 0 : y.c(i4, arrayList));
        return nVar.f1993a.f1927d.f2172e.getLineForOffset(nVar.a(i4)) + nVar.f1996d;
    }

    public final int b(float f4) {
        ArrayList arrayList = (ArrayList) this.f1951b.f1190e;
        int iS = 0;
        if (f4 > 0.0f) {
            if (f4 < ((n) e3.m.d0(arrayList)).f1999g) {
                int size = arrayList.size() - 1;
                int i4 = 0;
                while (true) {
                    if (i4 > size) {
                        iS = -(i4 + 1);
                        break;
                    }
                    int i5 = (i4 + size) >>> 1;
                    n nVar = (n) arrayList.get(i5);
                    char c4 = nVar.f1998f > f4 ? (char) 1 : nVar.f1999g <= f4 ? (char) 65535 : (char) 0;
                    if (c4 >= 0) {
                        if (c4 <= 0) {
                            iS = i5;
                            break;
                        }
                        size = i5 - 1;
                    } else {
                        i4 = i5 + 1;
                    }
                }
            } else {
                iS = e3.n.S(arrayList);
            }
        }
        n nVar2 = (n) arrayList.get(iS);
        int i6 = nVar2.f1995c;
        int i7 = nVar2.f1996d;
        if (i6 - nVar2.f1994b == 0) {
            return i7;
        }
        a aVar = nVar2.f1993a;
        float f5 = f4 - nVar2.f1998f;
        m1.k kVar = aVar.f1927d;
        return kVar.f2172e.getLineForVertical(((int) f5) - kVar.f2174g) + i7;
    }

    public final int c(int i4) {
        f0.k kVar = this.f1951b;
        kVar.b(i4);
        ArrayList arrayList = (ArrayList) kVar.f1190e;
        n nVar = (n) arrayList.get(y.d(i4, arrayList));
        a aVar = nVar.f1993a;
        return aVar.f1927d.f2172e.getLineStart(i4 - nVar.f1996d) + nVar.f1994b;
    }

    public final float d(int i4) {
        f0.k kVar = this.f1951b;
        kVar.b(i4);
        ArrayList arrayList = (ArrayList) kVar.f1190e;
        n nVar = (n) arrayList.get(y.d(i4, arrayList));
        a aVar = nVar.f1993a;
        return aVar.f1927d.f(i4 - nVar.f1996d) + nVar.f1998f;
    }

    public final v1.j e(int i4) {
        f0.k kVar = this.f1951b;
        ArrayList arrayList = (ArrayList) kVar.f1190e;
        m mVar = (m) kVar.f1188c;
        boolean z4 = false;
        if (i4 >= 0 && i4 <= ((e) mVar.f1989b).f1957e.length()) {
            z4 = true;
        }
        if (!z4) {
            q1.a.a("offset(" + i4 + ") is out of bounds [0, " + ((e) mVar.f1989b).f1957e.length() + ']');
        }
        n nVar = (n) arrayList.get(i4 == ((e) ((m) kVar.f1188c).f1989b).f1957e.length() ? e3.n.S(arrayList) : y.c(i4, arrayList));
        a aVar = nVar.f1993a;
        int iA = nVar.a(i4);
        m1.k kVar2 = aVar.f1927d;
        return kVar2.f2172e.getParagraphDirection(kVar2.f2172e.getLineForOffset(iA)) == 1 ? v1.j.f3538d : v1.j.f3539e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return p3.g.a(this.f1950a, d0Var.f1950a) && this.f1951b.equals(d0Var.f1951b) && o.d.m(this.f1952c, d0Var.f1952c) && this.f1953d == d0Var.f1953d && this.f1954e == d0Var.f1954e && p3.g.a(this.f1955f, d0Var.f1955f);
    }

    public final int hashCode() {
        return this.f1955f.hashCode() + b1.c.a(this.f1954e, b1.c.a(this.f1953d, b1.c.c((this.f1951b.hashCode() + (this.f1950a.hashCode() * 31)) * 31, 31, this.f1952c), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextLayoutResult(layoutInput=");
        sb.append(this.f1950a);
        sb.append(", multiParagraph=");
        sb.append(this.f1951b);
        sb.append(", size=");
        StringBuilder sb2 = new StringBuilder();
        long j4 = this.f1952c;
        sb2.append((int) (j4 >> 32));
        sb2.append(" x ");
        sb2.append((int) (j4 & 4294967295L));
        sb.append((Object) sb2.toString());
        sb.append(", firstBaseline=");
        sb.append(this.f1953d);
        sb.append(", lastBaseline=");
        sb.append(this.f1954e);
        sb.append(", placeholderRects=");
        sb.append(this.f1955f);
        sb.append(')');
        return sb.toString();
    }
}
