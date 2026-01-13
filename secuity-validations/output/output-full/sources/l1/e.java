package l1;

import b1.d1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements CharSequence {

    /* renamed from: d, reason: collision with root package name */
    public final List f1956d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1957e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f1958f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f1959g;

    static {
        d1 d1Var = x.f2020a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b2, code lost:
    
        r1.a(r3.f1937c);
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(java.util.List r9, java.lang.String r10) {
        /*
            r8 = this;
            r8.<init>()
            r8.f1956d = r9
            r8.f1957e = r10
            r10 = 0
            r0 = 0
            if (r9 == 0) goto L3c
            int r1 = r9.size()
            r2 = r10
            r3 = r0
            r4 = r3
        L12:
            if (r2 >= r1) goto L3e
            java.lang.Object r5 = r9.get(r2)
            l1.c r5 = (l1.c) r5
            java.lang.Object r6 = r5.f1935a
            boolean r7 = r6 instanceof l1.z
            if (r7 == 0) goto L2b
            if (r3 != 0) goto L27
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L27:
            r3.add(r5)
            goto L39
        L2b:
            boolean r6 = r6 instanceof l1.q
            if (r6 == 0) goto L39
            if (r4 != 0) goto L36
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L36:
            r4.add(r5)
        L39:
            int r2 = r2 + 1
            goto L12
        L3c:
            r3 = r0
            r4 = r3
        L3e:
            r8.f1958f = r3
            r8.f1959g = r4
            if (r4 == 0) goto L4e
            l1.d r9 = new l1.d
            r9.<init>(r10)
            java.util.List r9 = e3.m.g0(r4, r9)
            goto L4f
        L4e:
            r9 = r0
        L4f:
            if (r9 == 0) goto Lba
            boolean r10 = r9.isEmpty()
            if (r10 == 0) goto L58
            goto Lba
        L58:
            java.lang.Object r10 = e3.m.Z(r9)
            l1.c r10 = (l1.c) r10
            int r10 = r10.f1937c
            int r1 = i.k.f1542a
            i.u r1 = new i.u
            r2 = 1
            r1.<init>(r2)
            r1.a(r10)
            int r10 = r9.size()
        L6f:
            if (r2 >= r10) goto Lba
            java.lang.Object r3 = r9.get(r2)
            l1.c r3 = (l1.c) r3
        L77:
            int r4 = r1.f1588b
            if (r4 == 0) goto Lb2
            if (r4 == 0) goto Lac
            int[] r5 = r1.f1587a
            int r6 = r4 + (-1)
            r5 = r5[r6]
            int r6 = r3.f1936b
            int r7 = r3.f1937c
            if (r6 < r5) goto L8f
            int r4 = r4 + (-1)
            r1.c(r4)
            goto L77
        L8f:
            if (r7 > r5) goto L92
            goto Lb2
        L92:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Paragraph overlap not allowed, end "
            r4.<init>(r6)
            r4.append(r7)
            java.lang.String r6 = " should be less than or equal to "
            r4.append(r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            q1.a.a(r4)
            goto Lb2
        Lac:
            java.lang.String r9 = "IntList is empty."
            j.a.e(r9)
            throw r0
        Lb2:
            int r3 = r3.f1937c
            r1.a(r3)
            int r2 = r2 + 1
            goto L6f
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.e.<init>(java.util.List, java.lang.String):void");
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f1957e.charAt(i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return p3.g.a(this.f1957e, eVar.f1957e) && p3.g.a(this.f1956d, eVar.f1956d);
    }

    public final int hashCode() {
        int iHashCode = this.f1957e.hashCode() * 31;
        List list = this.f1956d;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1957e.length();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
    @Override // java.lang.CharSequence
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence subSequence(int r11, int r12) {
        /*
            r10 = this;
            r0 = 41
            java.lang.String r1 = "start ("
            if (r11 > r12) goto L7
            goto L21
        L7:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r11)
            java.lang.String r3 = ") should be less or equal to end ("
            r2.append(r3)
            r2.append(r12)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            q1.a.a(r2)
        L21:
            java.lang.String r2 = r10.f1957e
            if (r11 != 0) goto L2c
            int r3 = r2.length()
            if (r12 != r3) goto L2c
            return r10
        L2c:
            java.lang.String r2 = r2.substring(r11, r12)
            java.lang.String r3 = "substring(...)"
            p3.g.d(r2, r3)
            int r3 = l1.f.f1964a
            if (r11 > r12) goto L3a
            goto L54
        L3a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r1)
            r3.append(r11)
            java.lang.String r1 = ") should be less than or equal to end ("
            r3.append(r1)
            r3.append(r12)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            q1.a.a(r0)
        L54:
            java.util.List r0 = r10.f1956d
            if (r0 != 0) goto L59
            goto L9a
        L59:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r0.size()
            r1.<init>(r3)
            int r3 = r0.size()
            r4 = 0
        L67:
            if (r4 >= r3) goto L94
            java.lang.Object r5 = r0.get(r4)
            l1.c r5 = (l1.c) r5
            int r6 = r5.f1936b
            int r7 = r5.f1937c
            boolean r6 = l1.f.a(r11, r12, r6, r7)
            if (r6 == 0) goto L91
            l1.c r6 = new l1.c
            java.lang.Object r8 = r5.f1935a
            int r9 = r5.f1936b
            int r9 = java.lang.Math.max(r11, r9)
            int r9 = r9 - r11
            int r7 = java.lang.Math.min(r12, r7)
            int r7 = r7 - r11
            java.lang.String r5 = r5.f1938d
            r6.<init>(r8, r9, r7, r5)
            r1.add(r6)
        L91:
            int r4 = r4 + 1
            goto L67
        L94:
            boolean r11 = r1.isEmpty()
            if (r11 == 0) goto L9b
        L9a:
            r1 = 0
        L9b:
            l1.e r11 = new l1.e
            r11.<init>(r1, r2)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.e.subSequence(int, int):java.lang.CharSequence");
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1957e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(String str) {
        this((List) null, str);
        int i4 = f.f1964a;
    }

    public /* synthetic */ e(String str, int i4) {
        this(str, e3.u.f1130d);
    }

    public e(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
