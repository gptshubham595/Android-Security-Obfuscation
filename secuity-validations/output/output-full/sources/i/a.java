package i;

import java.util.AbstractSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends AbstractSet {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f1458d;

    public a(f fVar) {
        this.f1458d = fVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new d(this.f1458d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f1458d.f1558f;
    }
}
