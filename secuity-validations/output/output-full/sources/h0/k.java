package h0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public interface k extends m {
    @Override // h0.m
    default boolean a(o3.c cVar) {
        return ((Boolean) cVar.h(this)).booleanValue();
    }

    @Override // h0.m
    default Object b(Object obj, o3.e eVar) {
        return eVar.g(obj, this);
    }
}
