package a0;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final e f17d;

    public g(d0.i iVar) {
        o[] oVarArr = new o[8];
        for (int i4 = 0; i4 < 8; i4++) {
            oVarArr[i4] = new q(this);
        }
        this.f17d = new e(iVar, oVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17d.f10f;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (Map.Entry) this.f17d.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f17d.remove();
    }
}
