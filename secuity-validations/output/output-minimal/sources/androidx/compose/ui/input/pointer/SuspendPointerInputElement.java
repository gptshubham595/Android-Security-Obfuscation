package androidx.compose.ui.input.pointer;

import d1.u0;
import java.util.Arrays;
import v3.h;
import v3.n;
import x0.k0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class SuspendPointerInputElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final Object f306b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f307c;

    /* renamed from: d, reason: collision with root package name */
    private final Object[] f308d;

    /* renamed from: e, reason: collision with root package name */
    private final PointerInputEventHandler f309e;

    public /* synthetic */ SuspendPointerInputElement(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i5, h hVar) {
        this((i5 & 1) != 0 ? null : obj, (i5 & 2) != 0 ? null : obj2, (i5 & 4) != 0 ? null : objArr, pointerInputEventHandler);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!n.a(this.f306b, suspendPointerInputElement.f306b) || !n.a(this.f307c, suspendPointerInputElement.f307c)) {
            return false;
        }
        Object[] objArr = this.f308d;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.f308d;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.f308d != null) {
            return false;
        }
        return this.f309e == suspendPointerInputElement.f309e;
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public k0 f() {
        return new k0(this.f306b, this.f307c, this.f308d, this.f309e);
    }

    public int hashCode() {
        Object obj = this.f306b;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f307c;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f308d;
        return ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31) + this.f309e.hashCode();
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(k0 k0Var) {
        k0Var.z1(this.f306b, this.f307c, this.f308d, this.f309e);
    }

    public SuspendPointerInputElement(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.f306b = obj;
        this.f307c = obj2;
        this.f308d = objArr;
        this.f309e = pointerInputEventHandler;
    }
}
