package androidx.compose.ui.input.pointer;

import b1.b1;
import h0.l;
import o1.b;
import p3.g;
import v0.n;
import v0.q;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class SuspendPointerInputElement extends b1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f145a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f146b;

    /* renamed from: c, reason: collision with root package name */
    public final n f147c;

    public SuspendPointerInputElement(Object obj, b bVar, n nVar, int i4) {
        bVar = (i4 & 2) != 0 ? null : bVar;
        this.f145a = obj;
        this.f146b = bVar;
        this.f147c = nVar;
    }

    @Override // b1.b1
    public final l d() {
        return new q(this.f145a, this.f146b, this.f147c);
    }

    @Override // b1.b1
    public final void e(l lVar) {
        q qVar = (q) lVar;
        Object obj = qVar.f3516r;
        Object obj2 = this.f145a;
        boolean z4 = !obj.equals(obj2);
        qVar.f3516r = obj2;
        Object obj3 = qVar.f3517s;
        Object obj4 = this.f146b;
        boolean z5 = g.a(obj3, obj4) ? z4 : true;
        qVar.f3517s = obj4;
        if (z5) {
            qVar.Z();
        }
        qVar.f3518t = this.f147c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        return this.f145a.equals(suspendPointerInputElement.f145a) && g.a(this.f146b, suspendPointerInputElement.f146b) && this.f147c == suspendPointerInputElement.f147c;
    }

    public final int hashCode() {
        int iHashCode = this.f145a.hashCode() * 31;
        Object obj = this.f146b;
        return this.f147c.hashCode() + ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 961);
    }
}
