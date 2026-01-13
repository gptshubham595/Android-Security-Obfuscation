package v;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m2 implements Iterable, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final c2 f3267d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3268e;

    /* renamed from: f, reason: collision with root package name */
    public final b f3269f;

    public m2(c2 c2Var, int i4, m0 m0Var, b bVar) {
        this.f3267d = c2Var;
        this.f3268e = i4;
        this.f3269f = bVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new l0(this.f3267d, this.f3268e, null, this.f3269f);
    }
}
