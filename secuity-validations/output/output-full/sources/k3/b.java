package k3;

import b1.c;
import e3.e;
import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends e implements a, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final Enum[] f1868d;

    public b(Enum[] enumArr) {
        this.f1868d = enumArr;
    }

    @Override // e3.a
    public final int a() {
        return this.f1868d.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    @Override // e3.a, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean contains(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof java.lang.Enum
            if (r0 != 0) goto L5
            goto L1a
        L5:
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r0 = r4.ordinal()
            if (r0 < 0) goto L15
            java.lang.Enum[] r1 = r3.f1868d
            int r2 = r1.length
            if (r0 >= r2) goto L15
            r0 = r1[r0]
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 != r4) goto L1a
            r4 = 1
            return r4
        L1a:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.b.contains(java.lang.Object):boolean");
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Enum[] enumArr = this.f1868d;
        int length = enumArr.length;
        if (i4 < 0 || i4 >= length) {
            throw new IndexOutOfBoundsException(c.e("index: ", i4, ", size: ", length));
        }
        return enumArr[i4];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    @Override // e3.e, java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int indexOf(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof java.lang.Enum
            if (r0 != 0) goto L5
            goto L19
        L5:
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r0 = r4.ordinal()
            if (r0 < 0) goto L15
            java.lang.Enum[] r1 = r3.f1868d
            int r2 = r1.length
            if (r0 >= r2) goto L15
            r1 = r1[r0]
            goto L16
        L15:
            r1 = 0
        L16:
            if (r1 != r4) goto L19
            return r0
        L19:
            r4 = -1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.b.indexOf(java.lang.Object):int");
    }

    @Override // e3.e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum) obj);
        }
        return -1;
    }
}
