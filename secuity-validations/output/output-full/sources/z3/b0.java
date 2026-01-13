package z3;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b0 extends a4.b implements o, e, a4.o {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4002i = AtomicReferenceFieldUpdater.newUpdater(b0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: h, reason: collision with root package name */
    public int f4003h;

    public b0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // a4.o
    public final e a(h3.i iVar, int i4, y3.a aVar) {
        return ((((i4 < 0 || i4 >= 2) && i4 != -2) || aVar != y3.a.f3775e) && !((i4 == 0 || i4 == -3) && aVar == y3.a.f3774d)) ? new a4.h(this, iVar, i4, aVar) : this;
    }

    @Override // z3.f
    public final Object b(Object obj, h3.d dVar) {
        if (obj == null) {
            obj = a4.c.f64b;
        }
        i(null, obj);
        return d3.n.f1059a;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Path cross not found for [B:58:0x00f7, B:59:0x00f8], limit reached: 66 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007e, B:30:0x0086, B:33:0x008d, B:34:0x0091, B:36:0x0094, B:46:0x00b5, B:49:0x00c5, B:50:0x00e1, B:56:0x00f1, B:53:0x00e8, B:55:0x00ee, B:38:0x009a, B:42:0x00a1, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0094 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007e, B:30:0x0086, B:33:0x008d, B:34:0x0091, B:36:0x0094, B:46:0x00b5, B:49:0x00c5, B:50:0x00e1, B:56:0x00f1, B:53:0x00e8, B:55:0x00ee, B:38:0x009a, B:42:0x00a1, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:28:0x007e, B:30:0x0086, B:33:0x008d, B:34:0x0091, B:36:0x0094, B:46:0x00b5, B:49:0x00c5, B:50:0x00e1, B:56:0x00f1, B:53:0x00e8, B:55:0x00ee, B:38:0x009a, B:42:0x00a1, B:21:0x0053, B:24:0x005d, B:27:0x006e), top: B:63:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00c4 -> B:28:0x007e). Please report as a decompilation issue!!! */
    @Override // z3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(z3.f r18, h3.d r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z3.b0.c(z3.f, h3.d):java.lang.Object");
    }

    @Override // a4.b
    public final a4.d e() {
        return new c0();
    }

    @Override // a4.b
    public final a4.d[] f() {
        return new c0[2];
    }

    @Override // z3.z
    public final Object getValue() {
        b4.u uVar = a4.c.f64b;
        Object obj = f4002i.get(this);
        if (obj == uVar) {
            return null;
        }
        return obj;
    }

    public final boolean i(Object obj, Object obj2) {
        int i4;
        a4.d[] dVarArr;
        b4.u uVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4002i;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !p3.g.a(obj3, obj)) {
                return false;
            }
            if (p3.g.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i5 = this.f4003h;
            if ((i5 & 1) != 0) {
                this.f4003h = i5 + 2;
                return true;
            }
            int i6 = i5 + 1;
            this.f4003h = i6;
            a4.d[] dVarArr2 = this.f59d;
            while (true) {
                c0[] c0VarArr = (c0[]) dVarArr2;
                if (c0VarArr != null) {
                    for (c0 c0Var : c0VarArr) {
                        if (c0Var != null) {
                            AtomicReference atomicReference = c0Var.f4007a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (uVar = s.f4056c)) {
                                    b4.u uVar2 = s.f4055b;
                                    if (obj4 != uVar2) {
                                        while (!atomicReference.compareAndSet(obj4, uVar2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((w3.g) obj4).n(d3.n.f1059a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, uVar)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i4 = this.f4003h;
                    if (i4 == i6) {
                        this.f4003h = i6 + 1;
                        return true;
                    }
                    dVarArr = this.f59d;
                }
                dVarArr2 = dVarArr;
                i6 = i4;
            }
        }
    }
}
