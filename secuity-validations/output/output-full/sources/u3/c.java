package u3;

import b1.i0;
import h2.o;
import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3122a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3123b;

    public c(Iterator it) {
        this.f3123b = it;
    }

    @Override // u3.d
    public final Iterator iterator() {
        switch (this.f3122a) {
            case 0:
                return new b0.c(this);
            default:
                return (Iterator) this.f3123b;
        }
    }

    public c(i0 i0Var) {
        int i4 = o.f1410l;
        this.f3123b = i0Var;
    }
}
