package m2;

import android.util.SparseArray;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f2230a;

    /* renamed from: b, reason: collision with root package name */
    public u f2231b;

    public t(int i4) {
        this.f2230a = new SparseArray(i4);
    }

    public final void a(u uVar, int i4, int i5) {
        int iA = uVar.a(i4);
        SparseArray sparseArray = this.f2230a;
        t tVar = sparseArray == null ? null : (t) sparseArray.get(iA);
        if (tVar == null) {
            tVar = new t(1);
            sparseArray.put(uVar.a(i4), tVar);
        }
        if (i5 > i4) {
            tVar.a(uVar, i4 + 1, i5);
        } else {
            tVar.f2231b = uVar;
        }
    }
}
