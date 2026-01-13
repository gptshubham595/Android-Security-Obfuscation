package j3;

import h3.j;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class g extends a {
    public g(h3.d dVar) {
        super(dVar);
        if (dVar != null && dVar.j() != j.f1457d) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // h3.d
    public final h3.i j() {
        return j.f1457d;
    }
}
