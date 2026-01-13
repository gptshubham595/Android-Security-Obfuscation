package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r0 extends a2.b {

    /* renamed from: h, reason: collision with root package name */
    public static r0 f226h;

    /* renamed from: i, reason: collision with root package name */
    public static final a2.b f227i = new a2.b(5);

    /* renamed from: g, reason: collision with root package name */
    public final Application f228g;

    public r0(Application application) {
        super(6);
        this.f228g = application;
    }

    @Override // a2.b, androidx.lifecycle.s0
    public final q0 a(Class cls) {
        Application application = this.f228g;
        if (application == null) {
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }
        if (!a.class.isAssignableFrom(cls)) {
            return o1.b.h(cls);
        }
        try {
            q0 q0Var = (q0) cls.getConstructor(Application.class).newInstance(application);
            p3.g.b(q0Var);
            return q0Var;
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (InstantiationException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException("Cannot create an instance of " + cls, e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException("Cannot create an instance of " + cls, e7);
        }
    }
}
