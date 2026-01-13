package u3;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3129a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3130b;

    /* renamed from: c, reason: collision with root package name */
    public final p3.h f3131c;

    public i(i iVar, b1.a aVar) {
        this.f3130b = iVar;
        this.f3131c = aVar;
    }

    @Override // u3.d
    public final Iterator iterator() {
        switch (this.f3129a) {
            case 0:
                return new h(this);
            default:
                return new v3.a(this);
        }
    }

    public i(CharSequence charSequence, c1.a aVar) {
        p3.g.e(charSequence, "input");
        this.f3130b = charSequence;
        this.f3131c = aVar;
    }
}
