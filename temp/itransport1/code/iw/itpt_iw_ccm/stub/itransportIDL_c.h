/*
 * Copyright 2001 Borland Software Corporation, Inc.
 *
 * GENERATED CODE --- DO NOT EDIT
 * 
 */

#ifndef __itransportIDL_idl___client
#define __itransportIDL_idl___client
#include "vpre.h"

#ifndef _corba_h_
# ifndef _VIS_INCLUDE_IR
# define _VIS_INCLUDE_IR
# endif   // _VIS_INCLUDE_IR
# include "corba.h"
#endif   // _corba_h_

namespace itransport {
  class  OctetList;
  typedef OctetList* OctetList_ptr;

  class  OctetList : private VISResource {
  private:
    ::CORBA::Octet *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::Octet *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::Octet* _data);

    OctetList(::CORBA::ULong _max = 0);
    OctetList(::CORBA::ULong max, ::CORBA::ULong length,
              ::CORBA::Octet *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    OctetList(const OctetList&);
    virtual ~OctetList();

    OctetList& operator=(const OctetList&);
    OctetList& operator=(const OctetList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::Octet *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::Octet *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::Octet* get_buffer() const;

    ::CORBA::Octet& operator[](::CORBA::ULong _index);
    const ::CORBA::Octet& operator[](::CORBA::ULong _index) const;

    static OctetList *_duplicate(OctetList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(OctetList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const OctetList&);
    friend VISistream& _marshal_out(VISistream&, OctetList&);

    friend VISostream& _marshal_in(VISostream& _strm, const OctetList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, OctetList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_OctetList;
  extern  ::CORBA::TypeCode_ptr _tc_OctetList_get();

   void _insert_into_any(::CORBA::Any& _a, const OctetList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, OctetList& _val);
  class  OctetList_out;

  class  OctetList_var {
    friend class OctetList_out;
     private:
    OctetList *_ptr;
     public:
    OctetList_var() : _ptr((OctetList*)NULL) {}
    OctetList_var(OctetList *_p) : _ptr(_p) {}
    OctetList_var(const OctetList_var& _var) :_ptr(OctetList::_duplicate(_var._ptr)){}
    virtual ~OctetList_var() { OctetList::_release(_ptr); }
    OctetList_var& operator=(OctetList* _p) {
      OctetList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    OctetList_var& operator=(const OctetList_var& _var) {
      OctetList::_release(_ptr);
      _ptr = OctetList::_duplicate(_var._ptr);
      return *this;
    }
    operator OctetList*() const { return _ptr; }

    OctetList* operator->() { return _ptr; }
    const OctetList* operator->() const { return _ptr; }

    operator OctetList&() { return *_ptr; }
    operator const OctetList&() const { return *_ptr; }

    const OctetList& in() const { return *_ptr; }
    OctetList& inout() { return *_ptr; }
    OctetList_ptr & out() {
      OctetList::_release(_ptr);
      _ptr = (OctetList *)NULL;
      return _ptr;
    }

    OctetList* _retn() {
      OctetList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (OctetList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const OctetList_var&);
    friend VISistream& _marshal_out(VISistream&, OctetList_var&);

    ::CORBA::Octet& operator[](::CORBA::ULong _index);
    const ::CORBA::Octet& operator[](::CORBA::ULong _index) const;

  };
  class  OctetList_out {
    private:
      OctetList_ptr& _ptr;
      static OctetList* _nil() { return (OctetList*)NULL; }

      void operator=(const OctetList_out&);
      void operator=(const OctetList_var&);
    public:
      OctetList_out(const OctetList_out& _o) : _ptr(_o._ptr) {}
      OctetList_out(OctetList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      OctetList_out(OctetList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      OctetList_out& operator=(OctetList* _p) {
        _ptr = _p;
        return *this;
      }
      operator OctetList_ptr&() { return _ptr; }
      OctetList_ptr& ptr() { return _ptr; }
      OctetList* operator->() { return _ptr; }
  };
  class  IntList;
  typedef IntList* IntList_ptr;

  class  IntList : private VISResource {
  private:
    ::CORBA::Long *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::Long *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::Long* _data);

    IntList(::CORBA::ULong _max = 0);
    IntList(::CORBA::ULong max, ::CORBA::ULong length, ::CORBA::Long *_data,
            ::CORBA::Boolean release = (::CORBA::Boolean)0);
    IntList(const IntList&);
    virtual ~IntList();

    IntList& operator=(const IntList&);
    IntList& operator=(const IntList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::Long *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::Long *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::Long* get_buffer() const;

    ::CORBA::Long& operator[](::CORBA::ULong _index);
    const ::CORBA::Long& operator[](::CORBA::ULong _index) const;

    static IntList *_duplicate(IntList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(IntList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const IntList&);
    friend VISistream& _marshal_out(VISistream&, IntList&);

    friend VISostream& _marshal_in(VISostream& _strm, const IntList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IntList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_IntList;
  extern  ::CORBA::TypeCode_ptr _tc_IntList_get();

   void _insert_into_any(::CORBA::Any& _a, const IntList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IntList& _val);
  class  IntList_out;

  class  IntList_var {
    friend class IntList_out;
     private:
    IntList *_ptr;
     public:
    IntList_var() : _ptr((IntList*)NULL) {}
    IntList_var(IntList *_p) : _ptr(_p) {}
    IntList_var(const IntList_var& _var) :_ptr(IntList::_duplicate(_var._ptr)){}
    virtual ~IntList_var() { IntList::_release(_ptr); }
    IntList_var& operator=(IntList* _p) {
      IntList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    IntList_var& operator=(const IntList_var& _var) {
      IntList::_release(_ptr);
      _ptr = IntList::_duplicate(_var._ptr);
      return *this;
    }
    operator IntList*() const { return _ptr; }

    IntList* operator->() { return _ptr; }
    const IntList* operator->() const { return _ptr; }

    operator IntList&() { return *_ptr; }
    operator const IntList&() const { return *_ptr; }

    const IntList& in() const { return *_ptr; }
    IntList& inout() { return *_ptr; }
    IntList_ptr & out() {
      IntList::_release(_ptr);
      _ptr = (IntList *)NULL;
      return _ptr;
    }

    IntList* _retn() {
      IntList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (IntList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IntList_var&);
    friend VISistream& _marshal_out(VISistream&, IntList_var&);

    ::CORBA::Long& operator[](::CORBA::ULong _index);
    const ::CORBA::Long& operator[](::CORBA::ULong _index) const;

  };
  class  IntList_out {
    private:
      IntList_ptr& _ptr;
      static IntList* _nil() { return (IntList*)NULL; }

      void operator=(const IntList_out&);
      void operator=(const IntList_var&);
    public:
      IntList_out(const IntList_out& _o) : _ptr(_o._ptr) {}
      IntList_out(IntList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IntList_out(IntList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IntList_out& operator=(IntList* _p) {
        _ptr = _p;
        return *this;
      }
      operator IntList_ptr&() { return _ptr; }
      IntList_ptr& ptr() { return _ptr; }
      IntList* operator->() { return _ptr; }
  };
  class  LongList;
  typedef LongList* LongList_ptr;

  class  LongList : private VISResource {
  private:
    ::CORBA::LongLong *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::LongLong *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::LongLong* _data);

    LongList(::CORBA::ULong _max = 0);
    LongList(::CORBA::ULong max, ::CORBA::ULong length,
             ::CORBA::LongLong *_data,
             ::CORBA::Boolean release = (::CORBA::Boolean)0);
    LongList(const LongList&);
    virtual ~LongList();

    LongList& operator=(const LongList&);
    LongList& operator=(const LongList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::LongLong *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::LongLong *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::LongLong* get_buffer() const;

    ::CORBA::LongLong& operator[](::CORBA::ULong _index);
    const ::CORBA::LongLong& operator[](::CORBA::ULong _index) const;

    static LongList *_duplicate(LongList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(LongList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const LongList&);
    friend VISistream& _marshal_out(VISistream&, LongList&);

    friend VISostream& _marshal_in(VISostream& _strm, const LongList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, LongList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_LongList;
  extern  ::CORBA::TypeCode_ptr _tc_LongList_get();

   void _insert_into_any(::CORBA::Any& _a, const LongList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, LongList& _val);
  class  LongList_out;

  class  LongList_var {
    friend class LongList_out;
     private:
    LongList *_ptr;
     public:
    LongList_var() : _ptr((LongList*)NULL) {}
    LongList_var(LongList *_p) : _ptr(_p) {}
    LongList_var(const LongList_var& _var) :_ptr(LongList::_duplicate(_var._ptr)){}
    virtual ~LongList_var() { LongList::_release(_ptr); }
    LongList_var& operator=(LongList* _p) {
      LongList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    LongList_var& operator=(const LongList_var& _var) {
      LongList::_release(_ptr);
      _ptr = LongList::_duplicate(_var._ptr);
      return *this;
    }
    operator LongList*() const { return _ptr; }

    LongList* operator->() { return _ptr; }
    const LongList* operator->() const { return _ptr; }

    operator LongList&() { return *_ptr; }
    operator const LongList&() const { return *_ptr; }

    const LongList& in() const { return *_ptr; }
    LongList& inout() { return *_ptr; }
    LongList_ptr & out() {
      LongList::_release(_ptr);
      _ptr = (LongList *)NULL;
      return _ptr;
    }

    LongList* _retn() {
      LongList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (LongList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const LongList_var&);
    friend VISistream& _marshal_out(VISistream&, LongList_var&);

    ::CORBA::LongLong& operator[](::CORBA::ULong _index);
    const ::CORBA::LongLong& operator[](::CORBA::ULong _index) const;

  };
  class  LongList_out {
    private:
      LongList_ptr& _ptr;
      static LongList* _nil() { return (LongList*)NULL; }

      void operator=(const LongList_out&);
      void operator=(const LongList_var&);
    public:
      LongList_out(const LongList_out& _o) : _ptr(_o._ptr) {}
      LongList_out(LongList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      LongList_out(LongList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      LongList_out& operator=(LongList* _p) {
        _ptr = _p;
        return *this;
      }
      operator LongList_ptr&() { return _ptr; }
      LongList_ptr& ptr() { return _ptr; }
      LongList* operator->() { return _ptr; }
  };
  class  FloatList;
  typedef FloatList* FloatList_ptr;

  class  FloatList : private VISResource {
  private:
    ::CORBA::Float *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::Float *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::Float* _data);

    FloatList(::CORBA::ULong _max = 0);
    FloatList(::CORBA::ULong max, ::CORBA::ULong length,
              ::CORBA::Float *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    FloatList(const FloatList&);
    virtual ~FloatList();

    FloatList& operator=(const FloatList&);
    FloatList& operator=(const FloatList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::Float *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::Float *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::Float* get_buffer() const;

    ::CORBA::Float& operator[](::CORBA::ULong _index);
    const ::CORBA::Float& operator[](::CORBA::ULong _index) const;

    static FloatList *_duplicate(FloatList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(FloatList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const FloatList&);
    friend VISistream& _marshal_out(VISistream&, FloatList&);

    friend VISostream& _marshal_in(VISostream& _strm, const FloatList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, FloatList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_FloatList;
  extern  ::CORBA::TypeCode_ptr _tc_FloatList_get();

   void _insert_into_any(::CORBA::Any& _a, const FloatList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, FloatList& _val);
  class  FloatList_out;

  class  FloatList_var {
    friend class FloatList_out;
     private:
    FloatList *_ptr;
     public:
    FloatList_var() : _ptr((FloatList*)NULL) {}
    FloatList_var(FloatList *_p) : _ptr(_p) {}
    FloatList_var(const FloatList_var& _var) :_ptr(FloatList::_duplicate(_var._ptr)){}
    virtual ~FloatList_var() { FloatList::_release(_ptr); }
    FloatList_var& operator=(FloatList* _p) {
      FloatList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    FloatList_var& operator=(const FloatList_var& _var) {
      FloatList::_release(_ptr);
      _ptr = FloatList::_duplicate(_var._ptr);
      return *this;
    }
    operator FloatList*() const { return _ptr; }

    FloatList* operator->() { return _ptr; }
    const FloatList* operator->() const { return _ptr; }

    operator FloatList&() { return *_ptr; }
    operator const FloatList&() const { return *_ptr; }

    const FloatList& in() const { return *_ptr; }
    FloatList& inout() { return *_ptr; }
    FloatList_ptr & out() {
      FloatList::_release(_ptr);
      _ptr = (FloatList *)NULL;
      return _ptr;
    }

    FloatList* _retn() {
      FloatList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (FloatList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const FloatList_var&);
    friend VISistream& _marshal_out(VISistream&, FloatList_var&);

    ::CORBA::Float& operator[](::CORBA::ULong _index);
    const ::CORBA::Float& operator[](::CORBA::ULong _index) const;

  };
  class  FloatList_out {
    private:
      FloatList_ptr& _ptr;
      static FloatList* _nil() { return (FloatList*)NULL; }

      void operator=(const FloatList_out&);
      void operator=(const FloatList_var&);
    public:
      FloatList_out(const FloatList_out& _o) : _ptr(_o._ptr) {}
      FloatList_out(FloatList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      FloatList_out(FloatList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      FloatList_out& operator=(FloatList* _p) {
        _ptr = _p;
        return *this;
      }
      operator FloatList_ptr&() { return _ptr; }
      FloatList_ptr& ptr() { return _ptr; }
      FloatList* operator->() { return _ptr; }
  };
  class  BooleanList;
  typedef BooleanList* BooleanList_ptr;

  class  BooleanList : private VISResource {
  private:
    ::CORBA::Boolean *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::Boolean *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::Boolean* _data);

    BooleanList(::CORBA::ULong _max = 0);
    BooleanList(::CORBA::ULong max, ::CORBA::ULong length,
                ::CORBA::Boolean *_data,
                ::CORBA::Boolean release = (::CORBA::Boolean)0);
    BooleanList(const BooleanList&);
    virtual ~BooleanList();

    BooleanList& operator=(const BooleanList&);
    BooleanList& operator=(const BooleanList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::Boolean *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::Boolean *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::Boolean* get_buffer() const;

    ::CORBA::Boolean& operator[](::CORBA::ULong _index);
    const ::CORBA::Boolean& operator[](::CORBA::ULong _index) const;

    static BooleanList *_duplicate(BooleanList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(BooleanList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const BooleanList&);
    friend VISistream& _marshal_out(VISistream&, BooleanList&);

    friend VISostream& _marshal_in(VISostream& _strm, const BooleanList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, BooleanList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_BooleanList;
  extern  ::CORBA::TypeCode_ptr _tc_BooleanList_get();

   void _insert_into_any(::CORBA::Any& _a, const BooleanList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, BooleanList& _val);
  class  BooleanList_out;

  class  BooleanList_var {
    friend class BooleanList_out;
     private:
    BooleanList *_ptr;
     public:
    BooleanList_var() : _ptr((BooleanList*)NULL) {}
    BooleanList_var(BooleanList *_p) : _ptr(_p) {}
    BooleanList_var(const BooleanList_var& _var) :_ptr(BooleanList::_duplicate(_var._ptr)){}
    virtual ~BooleanList_var() { BooleanList::_release(_ptr); }
    BooleanList_var& operator=(BooleanList* _p) {
      BooleanList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    BooleanList_var& operator=(const BooleanList_var& _var) {
      BooleanList::_release(_ptr);
      _ptr = BooleanList::_duplicate(_var._ptr);
      return *this;
    }
    operator BooleanList*() const { return _ptr; }

    BooleanList* operator->() { return _ptr; }
    const BooleanList* operator->() const { return _ptr; }

    operator BooleanList&() { return *_ptr; }
    operator const BooleanList&() const { return *_ptr; }

    const BooleanList& in() const { return *_ptr; }
    BooleanList& inout() { return *_ptr; }
    BooleanList_ptr & out() {
      BooleanList::_release(_ptr);
      _ptr = (BooleanList *)NULL;
      return _ptr;
    }

    BooleanList* _retn() {
      BooleanList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (BooleanList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const BooleanList_var&);
    friend VISistream& _marshal_out(VISistream&, BooleanList_var&);

    ::CORBA::Boolean& operator[](::CORBA::ULong _index);
    const ::CORBA::Boolean& operator[](::CORBA::ULong _index) const;

  };
  class  BooleanList_out {
    private:
      BooleanList_ptr& _ptr;
      static BooleanList* _nil() { return (BooleanList*)NULL; }

      void operator=(const BooleanList_out&);
      void operator=(const BooleanList_var&);
    public:
      BooleanList_out(const BooleanList_out& _o) : _ptr(_o._ptr) {}
      BooleanList_out(BooleanList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      BooleanList_out(BooleanList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      BooleanList_out& operator=(BooleanList* _p) {
        _ptr = _p;
        return *this;
      }
      operator BooleanList_ptr&() { return _ptr; }
      BooleanList_ptr& ptr() { return _ptr; }
      BooleanList* operator->() { return _ptr; }
  };
  class  CharList;
  typedef CharList* CharList_ptr;

  class  CharList : private VISResource {
  private:
    ::CORBA::WChar *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static ::CORBA::WChar *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(::CORBA::WChar* _data);

    CharList(::CORBA::ULong _max = 0);
    CharList(::CORBA::ULong max, ::CORBA::ULong length, ::CORBA::WChar *_data,
             ::CORBA::Boolean release = (::CORBA::Boolean)0);
    CharList(const CharList&);
    virtual ~CharList();

    CharList& operator=(const CharList&);
    CharList& operator=(const CharList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 ::CORBA::WChar *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    ::CORBA::WChar *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const ::CORBA::WChar* get_buffer() const;

    ::CORBA::WChar& operator[](::CORBA::ULong _index);
    const ::CORBA::WChar& operator[](::CORBA::ULong _index) const;

    static CharList *_duplicate(CharList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(CharList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const CharList&);
    friend VISistream& _marshal_out(VISistream&, CharList&);

    friend VISostream& _marshal_in(VISostream& _strm, const CharList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, CharList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_CharList;
  extern  ::CORBA::TypeCode_ptr _tc_CharList_get();

   void _insert_into_any(::CORBA::Any& _a, const CharList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, CharList& _val);
  class  CharList_out;

  class  CharList_var {
    friend class CharList_out;
     private:
    CharList *_ptr;
     public:
    CharList_var() : _ptr((CharList*)NULL) {}
    CharList_var(CharList *_p) : _ptr(_p) {}
    CharList_var(const CharList_var& _var) :_ptr(CharList::_duplicate(_var._ptr)){}
    virtual ~CharList_var() { CharList::_release(_ptr); }
    CharList_var& operator=(CharList* _p) {
      CharList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    CharList_var& operator=(const CharList_var& _var) {
      CharList::_release(_ptr);
      _ptr = CharList::_duplicate(_var._ptr);
      return *this;
    }
    operator CharList*() const { return _ptr; }

    CharList* operator->() { return _ptr; }
    const CharList* operator->() const { return _ptr; }

    operator CharList&() { return *_ptr; }
    operator const CharList&() const { return *_ptr; }

    const CharList& in() const { return *_ptr; }
    CharList& inout() { return *_ptr; }
    CharList_ptr & out() {
      CharList::_release(_ptr);
      _ptr = (CharList *)NULL;
      return _ptr;
    }

    CharList* _retn() {
      CharList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (CharList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const CharList_var&);
    friend VISistream& _marshal_out(VISistream&, CharList_var&);

    ::CORBA::WChar& operator[](::CORBA::ULong _index);
    const ::CORBA::WChar& operator[](::CORBA::ULong _index) const;

  };
  class  CharList_out {
    private:
      CharList_ptr& _ptr;
      static CharList* _nil() { return (CharList*)NULL; }

      void operator=(const CharList_out&);
      void operator=(const CharList_var&);
    public:
      CharList_out(const CharList_out& _o) : _ptr(_o._ptr) {}
      CharList_out(CharList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      CharList_out(CharList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      CharList_out& operator=(CharList* _p) {
        _ptr = _p;
        return *this;
      }
      operator CharList_ptr&() { return _ptr; }
      CharList_ptr& ptr() { return _ptr; }
      CharList* operator->() { return _ptr; }
  };
  class  StringList;
  typedef StringList* StringList_ptr;

  class  StringList : private VISResource {
  private:
    char* *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static char* *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(char** _data);
    static void freebuf_elems(char* *_data, ::CORBA::ULong _nelems);

    class  Sequence_StringList {
      friend class StringList;
       private:
      ::CORBA::Boolean _release_flag;
      char* &_ptr;

      void release() {
        if (_release_flag) {
          ::CORBA::string_free(_ptr);
          _ptr = (char *) NULL;
        }
      }

   public:
      Sequence_StringList(char* &_p, ::CORBA::Boolean _rel)
       : _ptr(_p), _release_flag(_rel) {}

      Sequence_StringList(const Sequence_StringList& _seq)
       : _ptr(_seq._ptr), _release_flag(_seq._release_flag) {}

      Sequence_StringList& operator=(const char *_p) {
        if (_ptr != _p) {
          release();
          _ptr = ::CORBA::string_dup(_p);
        }
        return *this;
      }

      Sequence_StringList& operator=(const ::CORBA::String_var &_p) {
        const char *ptr = _p;
        if (_ptr != ptr) {
          release();
          _ptr = ::CORBA::string_dup(_p);
        }
        return *this;
      }

      Sequence_StringList& operator=(char* _p) {
        if (_ptr != _p) {
          release();
          _ptr = _p;
        }
        return *this;
      }

      Sequence_StringList& operator=(const Sequence_StringList& _p) {
        if (_ptr != _p._ptr) {
          if (_release_flag) {
            release();
            _ptr = ::CORBA::string_dup(_p._ptr);
          } else
            _ptr = _p._ptr;
        }
        return *this;
      }

      operator const char* () const { return _ptr; }
      operator char* () { return _ptr; }
    };

    StringList(::CORBA::ULong _max = 0);
    StringList(::CORBA::ULong max, ::CORBA::ULong length, char* *_data,
               ::CORBA::Boolean release = (::CORBA::Boolean)0);
    StringList(const StringList&);
    virtual ~StringList();

    StringList& operator=(const StringList&);
    StringList& operator=(const StringList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, char* *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    char* *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const char* const * get_buffer() const;

    Sequence_StringList operator[](::CORBA::ULong _index);
    const Sequence_StringList operator[](::CORBA::ULong _index) const;

    static StringList *_duplicate(StringList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(StringList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const StringList&);
    friend VISistream& _marshal_out(VISistream&, StringList&);

    friend VISostream& _marshal_in(VISostream& _strm, const StringList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, StringList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_StringList;
  extern  ::CORBA::TypeCode_ptr _tc_StringList_get();

   void _insert_into_any(::CORBA::Any& _a, const StringList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, StringList& _val);
  class  StringList_out;

  class  StringList_var {
    friend class StringList_out;
     private:
    StringList *_ptr;
     public:
    StringList_var() : _ptr((StringList*)NULL) {}
    StringList_var(StringList *_p) : _ptr(_p) {}
    StringList_var(const StringList_var& _var) :_ptr(StringList::_duplicate(_var._ptr)){}
    virtual ~StringList_var() { StringList::_release(_ptr); }
    StringList_var& operator=(StringList* _p) {
      StringList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    StringList_var& operator=(const StringList_var& _var) {
      StringList::_release(_ptr);
      _ptr = StringList::_duplicate(_var._ptr);
      return *this;
    }
    operator StringList*() const { return _ptr; }

    StringList* operator->() { return _ptr; }
    const StringList* operator->() const { return _ptr; }

    operator StringList&() { return *_ptr; }
    operator const StringList&() const { return *_ptr; }

    const StringList& in() const { return *_ptr; }
    StringList& inout() { return *_ptr; }
    StringList_ptr & out() {
      StringList::_release(_ptr);
      _ptr = (StringList *)NULL;
      return _ptr;
    }

    StringList* _retn() {
      StringList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (StringList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const StringList_var&);
    friend VISistream& _marshal_out(VISistream&, StringList_var&);

    StringList::Sequence_StringList operator[](::CORBA::ULong _index);
    const StringList::Sequence_StringList operator[](::CORBA::ULong _index) const;

  };
  class  StringList_out {
    private:
      StringList_ptr& _ptr;
      static StringList* _nil() { return (StringList*)NULL; }

      void operator=(const StringList_out&);
      void operator=(const StringList_var&);
    public:
      StringList_out(const StringList_out& _o) : _ptr(_o._ptr) {}
      StringList_out(StringList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      StringList_out(StringList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      StringList_out& operator=(StringList* _p) {
        _ptr = _p;
        return *this;
      }
      operator StringList_ptr&() { return _ptr; }
      StringList_ptr& ptr() { return _ptr; }
      StringList* operator->() { return _ptr; }
  };
  // idl struct: itransport::FgVmsBitmap
  struct  FgVmsBitmap {

    ::CORBA::String_var equipId;
    ::CORBA::String_var systemId;
    ::CORBA::LongLong dateTime;
    OctetList image;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const FgVmsBitmap&);
    friend VISistream& _marshal_out(VISistream&, FgVmsBitmap&);

    friend VISostream& _marshal_in(VISostream& _strm, const FgVmsBitmap* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, FgVmsBitmap*& _obj);

  };
  typedef FgVmsBitmap * FgVmsBitmap_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_FgVmsBitmap;
  extern  ::CORBA::TypeCode_ptr _tc_FgVmsBitmap_get();

   void _insert_into_any(::CORBA::Any& _a, const FgVmsBitmap& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, FgVmsBitmap& _val);

  class  FgVmsBitmap_out;

  class  FgVmsBitmap_var {
    friend class FgVmsBitmap_out;
  private:
    FgVmsBitmap_ptr _ptr;
  public:
    FgVmsBitmap_var() : _ptr((FgVmsBitmap*)NULL) {}
    FgVmsBitmap_var(FgVmsBitmap *_p) : _ptr(_p) {}

    FgVmsBitmap_var(const FgVmsBitmap_var& _var) {
      _ptr = _var._ptr ? (new FgVmsBitmap(*_var._ptr)) : (FgVmsBitmap*)NULL;
    }

    virtual ~FgVmsBitmap_var() { delete _ptr; }
    FgVmsBitmap_var& operator=(FgVmsBitmap* _p);
    FgVmsBitmap_var& operator=(const FgVmsBitmap_var& _var);
    operator FgVmsBitmap*() const { return _ptr; }

    FgVmsBitmap* operator->() { return _ptr; }
    const FgVmsBitmap* operator->() const { return _ptr; }

    operator FgVmsBitmap&() { return *_ptr; }
    operator const FgVmsBitmap&() const { return *_ptr; }

    const FgVmsBitmap& in() const { return *_ptr; }
    FgVmsBitmap& inout() { return *_ptr; }
    FgVmsBitmap_ptr& out() {
      delete _ptr;
      _ptr = (FgVmsBitmap_ptr) NULL;
      return _ptr;
    }

    FgVmsBitmap_ptr _retn() {
      FgVmsBitmap_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (FgVmsBitmap_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const FgVmsBitmap_var&);
    friend VISistream& _marshal_out(VISistream&, FgVmsBitmap_var&);
  };
  class  FgVmsBitmap_out {
    private:
      FgVmsBitmap_ptr& _ptr;
      static FgVmsBitmap* _nil() { return (FgVmsBitmap*)NULL; }

      void operator=(const FgVmsBitmap_out&);
      void operator=(const FgVmsBitmap_var&);
    public:
      FgVmsBitmap_out(const FgVmsBitmap_out& _o) : _ptr(_o._ptr) {}
      FgVmsBitmap_out(FgVmsBitmap_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      FgVmsBitmap_out(FgVmsBitmap_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      FgVmsBitmap_out& operator=(FgVmsBitmap* _p) {
        _ptr = _p;
        return *this;
      }
      operator FgVmsBitmap_ptr&() { return _ptr; }
      FgVmsBitmap_ptr& ptr() { return _ptr; }
      FgVmsBitmap* operator->() { return _ptr; }
  };
  class  FgVmsBitmapSeq;
  typedef FgVmsBitmapSeq* FgVmsBitmapSeq_ptr;

  class  FgVmsBitmapSeq : private VISResource {
  private:
    FgVmsBitmap *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static FgVmsBitmap *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(FgVmsBitmap* _data);

    FgVmsBitmapSeq(::CORBA::ULong _max = 0);
    FgVmsBitmapSeq(::CORBA::ULong max, ::CORBA::ULong length,
                   FgVmsBitmap *_data,
                   ::CORBA::Boolean release = (::CORBA::Boolean)0);
    FgVmsBitmapSeq(const FgVmsBitmapSeq&);
    virtual ~FgVmsBitmapSeq();

    FgVmsBitmapSeq& operator=(const FgVmsBitmapSeq&);
    FgVmsBitmapSeq& operator=(const FgVmsBitmapSeq* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, FgVmsBitmap *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    FgVmsBitmap *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const FgVmsBitmap* get_buffer() const;

    FgVmsBitmap& operator[](::CORBA::ULong _index);
    const FgVmsBitmap& operator[](::CORBA::ULong _index) const;

    static FgVmsBitmapSeq *_duplicate(FgVmsBitmapSeq* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(FgVmsBitmapSeq *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const FgVmsBitmapSeq&);
    friend VISistream& _marshal_out(VISistream&, FgVmsBitmapSeq&);

    friend VISostream& _marshal_in(VISostream& _strm, const FgVmsBitmapSeq* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, FgVmsBitmapSeq_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_FgVmsBitmapSeq;
  extern  ::CORBA::TypeCode_ptr _tc_FgVmsBitmapSeq_get();

   void _insert_into_any(::CORBA::Any& _a, const FgVmsBitmapSeq& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, FgVmsBitmapSeq& _val);
  class  FgVmsBitmapSeq_out;

  class  FgVmsBitmapSeq_var {
    friend class FgVmsBitmapSeq_out;
     private:
    FgVmsBitmapSeq *_ptr;
     public:
    FgVmsBitmapSeq_var() : _ptr((FgVmsBitmapSeq*)NULL) {}
    FgVmsBitmapSeq_var(FgVmsBitmapSeq *_p) : _ptr(_p) {}
    FgVmsBitmapSeq_var(const FgVmsBitmapSeq_var& _var) :_ptr(FgVmsBitmapSeq::_duplicate(_var._ptr)){}
    virtual ~FgVmsBitmapSeq_var() { FgVmsBitmapSeq::_release(_ptr); }
    FgVmsBitmapSeq_var& operator=(FgVmsBitmapSeq* _p) {
      FgVmsBitmapSeq::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    FgVmsBitmapSeq_var& operator=(const FgVmsBitmapSeq_var& _var) {
      FgVmsBitmapSeq::_release(_ptr);
      _ptr = FgVmsBitmapSeq::_duplicate(_var._ptr);
      return *this;
    }
    operator FgVmsBitmapSeq*() const { return _ptr; }

    FgVmsBitmapSeq* operator->() { return _ptr; }
    const FgVmsBitmapSeq* operator->() const { return _ptr; }

    operator FgVmsBitmapSeq&() { return *_ptr; }
    operator const FgVmsBitmapSeq&() const { return *_ptr; }

    const FgVmsBitmapSeq& in() const { return *_ptr; }
    FgVmsBitmapSeq& inout() { return *_ptr; }
    FgVmsBitmapSeq_ptr & out() {
      FgVmsBitmapSeq::_release(_ptr);
      _ptr = (FgVmsBitmapSeq *)NULL;
      return _ptr;
    }

    FgVmsBitmapSeq* _retn() {
      FgVmsBitmapSeq* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (FgVmsBitmapSeq *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const FgVmsBitmapSeq_var&);
    friend VISistream& _marshal_out(VISistream&, FgVmsBitmapSeq_var&);

    FgVmsBitmap& operator[](::CORBA::ULong _index);
    const FgVmsBitmap& operator[](::CORBA::ULong _index) const;

  };
  class  FgVmsBitmapSeq_out {
    private:
      FgVmsBitmapSeq_ptr& _ptr;
      static FgVmsBitmapSeq* _nil() { return (FgVmsBitmapSeq*)NULL; }

      void operator=(const FgVmsBitmapSeq_out&);
      void operator=(const FgVmsBitmapSeq_var&);
    public:
      FgVmsBitmapSeq_out(const FgVmsBitmapSeq_out& _o) : _ptr(_o._ptr) {}
      FgVmsBitmapSeq_out(FgVmsBitmapSeq_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      FgVmsBitmapSeq_out(FgVmsBitmapSeq_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      FgVmsBitmapSeq_out& operator=(FgVmsBitmapSeq* _p) {
        _ptr = _p;
        return *this;
      }
      operator FgVmsBitmapSeq_ptr&() { return _ptr; }
      FgVmsBitmapSeq_ptr& ptr() { return _ptr; }
      FgVmsBitmapSeq* operator->() { return _ptr; }
  };
  // idl struct: itransport::structincident
  struct  structincident {

    ::CORBA::String_var num;
    ::CORBA::String_var typ;
    ::CORBA::Long sdt_date;
    ::CORBA::Long sdt_time;
    ::CORBA::Long edt_date;
    ::CORBA::Long edt_time;
    ::CORBA::String_var ori;
    ::CORBA::String_var ver;
    ::CORBA::String_var road_name;
    ::CORBA::Long upid1;
    ::CORBA::Long dnid1;
    ::CORBA::Long upid2;
    ::CORBA::Long dnid2;
    ::CORBA::String_var ptz;
    ::CORBA::String_var ptzpos;
    ::CORBA::String_var ld1;
    ::CORBA::String_var ld2;
    ::CORBA::String_var comm;
    ::CORBA::Long cnum;
    ::CORBA::String_var others;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structincident&);
    friend VISistream& _marshal_out(VISistream&, structincident&);

    friend VISostream& _marshal_in(VISostream& _strm, const structincident* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structincident*& _obj);

  };
  typedef structincident * structincident_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structincident;
  extern  ::CORBA::TypeCode_ptr _tc_structincident_get();

   void _insert_into_any(::CORBA::Any& _a, const structincident& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structincident& _val);

  class  structincident_out;

  class  structincident_var {
    friend class structincident_out;
  private:
    structincident_ptr _ptr;
  public:
    structincident_var() : _ptr((structincident*)NULL) {}
    structincident_var(structincident *_p) : _ptr(_p) {}

    structincident_var(const structincident_var& _var) {
      _ptr = _var._ptr ? (new structincident(*_var._ptr)) : (structincident*)NULL;
    }

    virtual ~structincident_var() { delete _ptr; }
    structincident_var& operator=(structincident* _p);
    structincident_var& operator=(const structincident_var& _var);
    operator structincident*() const { return _ptr; }

    structincident* operator->() { return _ptr; }
    const structincident* operator->() const { return _ptr; }

    operator structincident&() { return *_ptr; }
    operator const structincident&() const { return *_ptr; }

    const structincident& in() const { return *_ptr; }
    structincident& inout() { return *_ptr; }
    structincident_ptr& out() {
      delete _ptr;
      _ptr = (structincident_ptr) NULL;
      return _ptr;
    }

    structincident_ptr _retn() {
      structincident_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structincident_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structincident_var&);
    friend VISistream& _marshal_out(VISistream&, structincident_var&);
  };
  class  structincident_out {
    private:
      structincident_ptr& _ptr;
      static structincident* _nil() { return (structincident*)NULL; }

      void operator=(const structincident_out&);
      void operator=(const structincident_var&);
    public:
      structincident_out(const structincident_out& _o) : _ptr(_o._ptr) {}
      structincident_out(structincident_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structincident_out(structincident_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structincident_out& operator=(structincident* _p) {
        _ptr = _p;
        return *this;
      }
      operator structincident_ptr&() { return _ptr; }
      structincident_ptr& ptr() { return _ptr; }
      structincident* operator->() { return _ptr; }
  };
  class  IncidentList;
  typedef IncidentList* IncidentList_ptr;

  class  IncidentList : private VISResource {
  private:
    structincident *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structincident *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structincident* _data);

    IncidentList(::CORBA::ULong _max = 0);
    IncidentList(::CORBA::ULong max, ::CORBA::ULong length,
                 structincident *_data,
                 ::CORBA::Boolean release = (::CORBA::Boolean)0);
    IncidentList(const IncidentList&);
    virtual ~IncidentList();

    IncidentList& operator=(const IncidentList&);
    IncidentList& operator=(const IncidentList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 structincident *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structincident *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structincident* get_buffer() const;

    structincident& operator[](::CORBA::ULong _index);
    const structincident& operator[](::CORBA::ULong _index) const;

    static IncidentList *_duplicate(IncidentList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(IncidentList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const IncidentList&);
    friend VISistream& _marshal_out(VISistream&, IncidentList&);

    friend VISostream& _marshal_in(VISostream& _strm, const IncidentList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IncidentList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_IncidentList;
  extern  ::CORBA::TypeCode_ptr _tc_IncidentList_get();

   void _insert_into_any(::CORBA::Any& _a, const IncidentList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IncidentList& _val);
  class  IncidentList_out;

  class  IncidentList_var {
    friend class IncidentList_out;
     private:
    IncidentList *_ptr;
     public:
    IncidentList_var() : _ptr((IncidentList*)NULL) {}
    IncidentList_var(IncidentList *_p) : _ptr(_p) {}
    IncidentList_var(const IncidentList_var& _var) :_ptr(IncidentList::_duplicate(_var._ptr)){}
    virtual ~IncidentList_var() { IncidentList::_release(_ptr); }
    IncidentList_var& operator=(IncidentList* _p) {
      IncidentList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    IncidentList_var& operator=(const IncidentList_var& _var) {
      IncidentList::_release(_ptr);
      _ptr = IncidentList::_duplicate(_var._ptr);
      return *this;
    }
    operator IncidentList*() const { return _ptr; }

    IncidentList* operator->() { return _ptr; }
    const IncidentList* operator->() const { return _ptr; }

    operator IncidentList&() { return *_ptr; }
    operator const IncidentList&() const { return *_ptr; }

    const IncidentList& in() const { return *_ptr; }
    IncidentList& inout() { return *_ptr; }
    IncidentList_ptr & out() {
      IncidentList::_release(_ptr);
      _ptr = (IncidentList *)NULL;
      return _ptr;
    }

    IncidentList* _retn() {
      IncidentList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (IncidentList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IncidentList_var&);
    friend VISistream& _marshal_out(VISistream&, IncidentList_var&);

    structincident& operator[](::CORBA::ULong _index);
    const structincident& operator[](::CORBA::ULong _index) const;

  };
  class  IncidentList_out {
    private:
      IncidentList_ptr& _ptr;
      static IncidentList* _nil() { return (IncidentList*)NULL; }

      void operator=(const IncidentList_out&);
      void operator=(const IncidentList_var&);
    public:
      IncidentList_out(const IncidentList_out& _o) : _ptr(_o._ptr) {}
      IncidentList_out(IncidentList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IncidentList_out(IncidentList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IncidentList_out& operator=(IncidentList* _p) {
        _ptr = _p;
        return *this;
      }
      operator IncidentList_ptr&() { return _ptr; }
      IncidentList_ptr& ptr() { return _ptr; }
      IncidentList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structalert
  struct  structalert {

    ::CORBA::String_var id;
    ::CORBA::Long s_date;
    ::CORBA::Long s_time;
    ::CORBA::Long e_date;
    ::CORBA::Long e_time;
    ::CORBA::String_var equip_id;
    ::CORBA::Long link_id;
    ::CORBA::Long node_id;
    ::CORBA::Octet status;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structalert&);
    friend VISistream& _marshal_out(VISistream&, structalert&);

    friend VISostream& _marshal_in(VISostream& _strm, const structalert* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structalert*& _obj);

  };
  typedef structalert * structalert_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structalert;
  extern  ::CORBA::TypeCode_ptr _tc_structalert_get();

   void _insert_into_any(::CORBA::Any& _a, const structalert& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structalert& _val);

  class  structalert_out;

  class  structalert_var {
    friend class structalert_out;
  private:
    structalert_ptr _ptr;
  public:
    structalert_var() : _ptr((structalert*)NULL) {}
    structalert_var(structalert *_p) : _ptr(_p) {}

    structalert_var(const structalert_var& _var) {
      _ptr = _var._ptr ? (new structalert(*_var._ptr)) : (structalert*)NULL;
    }

    virtual ~structalert_var() { delete _ptr; }
    structalert_var& operator=(structalert* _p);
    structalert_var& operator=(const structalert_var& _var);
    operator structalert*() const { return _ptr; }

    structalert* operator->() { return _ptr; }
    const structalert* operator->() const { return _ptr; }

    operator structalert&() { return *_ptr; }
    operator const structalert&() const { return *_ptr; }

    const structalert& in() const { return *_ptr; }
    structalert& inout() { return *_ptr; }
    structalert_ptr& out() {
      delete _ptr;
      _ptr = (structalert_ptr) NULL;
      return _ptr;
    }

    structalert_ptr _retn() {
      structalert_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structalert_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structalert_var&);
    friend VISistream& _marshal_out(VISistream&, structalert_var&);
  };
  class  structalert_out {
    private:
      structalert_ptr& _ptr;
      static structalert* _nil() { return (structalert*)NULL; }

      void operator=(const structalert_out&);
      void operator=(const structalert_var&);
    public:
      structalert_out(const structalert_out& _o) : _ptr(_o._ptr) {}
      structalert_out(structalert_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structalert_out(structalert_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structalert_out& operator=(structalert* _p) {
        _ptr = _p;
        return *this;
      }
      operator structalert_ptr&() { return _ptr; }
      structalert_ptr& ptr() { return _ptr; }
      structalert* operator->() { return _ptr; }
  };
  class  AlertList;
  typedef AlertList* AlertList_ptr;

  class  AlertList : private VISResource {
  private:
    structalert *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structalert *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structalert* _data);

    AlertList(::CORBA::ULong _max = 0);
    AlertList(::CORBA::ULong max, ::CORBA::ULong length, structalert *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    AlertList(const AlertList&);
    virtual ~AlertList();

    AlertList& operator=(const AlertList&);
    AlertList& operator=(const AlertList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, structalert *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structalert *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structalert* get_buffer() const;

    structalert& operator[](::CORBA::ULong _index);
    const structalert& operator[](::CORBA::ULong _index) const;

    static AlertList *_duplicate(AlertList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(AlertList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const AlertList&);
    friend VISistream& _marshal_out(VISistream&, AlertList&);

    friend VISostream& _marshal_in(VISostream& _strm, const AlertList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, AlertList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_AlertList;
  extern  ::CORBA::TypeCode_ptr _tc_AlertList_get();

   void _insert_into_any(::CORBA::Any& _a, const AlertList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, AlertList& _val);
  class  AlertList_out;

  class  AlertList_var {
    friend class AlertList_out;
     private:
    AlertList *_ptr;
     public:
    AlertList_var() : _ptr((AlertList*)NULL) {}
    AlertList_var(AlertList *_p) : _ptr(_p) {}
    AlertList_var(const AlertList_var& _var) :_ptr(AlertList::_duplicate(_var._ptr)){}
    virtual ~AlertList_var() { AlertList::_release(_ptr); }
    AlertList_var& operator=(AlertList* _p) {
      AlertList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    AlertList_var& operator=(const AlertList_var& _var) {
      AlertList::_release(_ptr);
      _ptr = AlertList::_duplicate(_var._ptr);
      return *this;
    }
    operator AlertList*() const { return _ptr; }

    AlertList* operator->() { return _ptr; }
    const AlertList* operator->() const { return _ptr; }

    operator AlertList&() { return *_ptr; }
    operator const AlertList&() const { return *_ptr; }

    const AlertList& in() const { return *_ptr; }
    AlertList& inout() { return *_ptr; }
    AlertList_ptr & out() {
      AlertList::_release(_ptr);
      _ptr = (AlertList *)NULL;
      return _ptr;
    }

    AlertList* _retn() {
      AlertList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (AlertList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const AlertList_var&);
    friend VISistream& _marshal_out(VISistream&, AlertList_var&);

    structalert& operator[](::CORBA::ULong _index);
    const structalert& operator[](::CORBA::ULong _index) const;

  };
  class  AlertList_out {
    private:
      AlertList_ptr& _ptr;
      static AlertList* _nil() { return (AlertList*)NULL; }

      void operator=(const AlertList_out&);
      void operator=(const AlertList_var&);
    public:
      AlertList_out(const AlertList_out& _o) : _ptr(_o._ptr) {}
      AlertList_out(AlertList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      AlertList_out(AlertList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      AlertList_out& operator=(AlertList* _p) {
        _ptr = _p;
        return *this;
      }
      operator AlertList_ptr&() { return _ptr; }
      AlertList_ptr& ptr() { return _ptr; }
      AlertList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structPartialIR
  struct  structPartialIR {

    ::CORBA::Long id;
    ::CORBA::Octet zone_id;
    ::CORBA::Octet type;
    ::CORBA::LongLong sdt_date;
    ::CORBA::LongLong edt_date;
    ::CORBA::Octet dir;
    ::CORBA::String_var road_name;
    ::CORBA::Float up_point;
    ::CORBA::Float dn_point;
    ::CORBA::Long up_link_id;
    ::CORBA::Long dn_link_id;
    ::CORBA::Double start_x_coor;
    ::CORBA::Double start_y_coor;
    ::CORBA::Double end_x_coor;
    ::CORBA::Double end_y_coor;
    ::CORBA::Long up_node_id;
    ::CORBA::Long dn_node_id;
    ::CORBA::String_var up_node_desc;
    ::CORBA::String_var dn_node_desc;
    ::CORBA::Long up_site_id;
    ::CORBA::Long dn_site_id;
    ::CORBA::Long dist_to_upnode;
    ::CORBA::Octet loc_type;
    ::CORBA::Octet loc_code;
    ::CORBA::String_var loc_detail;
    ::CORBA::Octet veri_state;
    ::CORBA::String_var lane_blockage;
    ::CORBA::Octet source;
    ::CORBA::Long cause;
    ::CORBA::Float dist_to_link_upnode;
    ::CORBA::Boolean congt_status;
    ::CORBA::LongLong congt_sdt_date;
    ::CORBA::LongLong congt_end_date;
    ::CORBA::Float q_end_point;
    ::CORBA::Double q_end_x_coor;
    ::CORBA::Double q_end_y_coor;
    ::CORBA::LongLong time_of_removal;
    ::CORBA::Octet type_detail;
    ::CORBA::Long fatal_no;
    ::CORBA::Long serious_no;
    ::CORBA::Long slight_no;
    ::CORBA::Octet visibility;
    ::CORBA::Boolean req_ip;
    ::CORBA::Boolean simulate_flag;
    ::CORBA::String_var comments;
    ::CORBA::LongLong dispatch_vrs_time;
    ::CORBA::LongLong dispatch_ltm_time;
    ::CORBA::Long display_link_id;
    ::CORBA::Long nb_of_veh;
    ::CORBA::Long important;
    ::CORBA::String_var congEndLocation;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structPartialIR&);
    friend VISistream& _marshal_out(VISistream&, structPartialIR&);

    friend VISostream& _marshal_in(VISostream& _strm, const structPartialIR* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structPartialIR*& _obj);

  };
  typedef structPartialIR * structPartialIR_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structPartialIR;
  extern  ::CORBA::TypeCode_ptr _tc_structPartialIR_get();

   void _insert_into_any(::CORBA::Any& _a, const structPartialIR& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structPartialIR& _val);

  class  structPartialIR_out;

  class  structPartialIR_var {
    friend class structPartialIR_out;
  private:
    structPartialIR_ptr _ptr;
  public:
    structPartialIR_var() : _ptr((structPartialIR*)NULL) {}
    structPartialIR_var(structPartialIR *_p) : _ptr(_p) {}

    structPartialIR_var(const structPartialIR_var& _var) {
      _ptr = _var._ptr ? (new structPartialIR(*_var._ptr)) : (structPartialIR*)NULL;
    }

    virtual ~structPartialIR_var() { delete _ptr; }
    structPartialIR_var& operator=(structPartialIR* _p);
    structPartialIR_var& operator=(const structPartialIR_var& _var);
    operator structPartialIR*() const { return _ptr; }

    structPartialIR* operator->() { return _ptr; }
    const structPartialIR* operator->() const { return _ptr; }

    operator structPartialIR&() { return *_ptr; }
    operator const structPartialIR&() const { return *_ptr; }

    const structPartialIR& in() const { return *_ptr; }
    structPartialIR& inout() { return *_ptr; }
    structPartialIR_ptr& out() {
      delete _ptr;
      _ptr = (structPartialIR_ptr) NULL;
      return _ptr;
    }

    structPartialIR_ptr _retn() {
      structPartialIR_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structPartialIR_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structPartialIR_var&);
    friend VISistream& _marshal_out(VISistream&, structPartialIR_var&);
  };
  class  structPartialIR_out {
    private:
      structPartialIR_ptr& _ptr;
      static structPartialIR* _nil() { return (structPartialIR*)NULL; }

      void operator=(const structPartialIR_out&);
      void operator=(const structPartialIR_var&);
    public:
      structPartialIR_out(const structPartialIR_out& _o) : _ptr(_o._ptr) {}
      structPartialIR_out(structPartialIR_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structPartialIR_out(structPartialIR_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structPartialIR_out& operator=(structPartialIR* _p) {
        _ptr = _p;
        return *this;
      }
      operator structPartialIR_ptr&() { return _ptr; }
      structPartialIR_ptr& ptr() { return _ptr; }
      structPartialIR* operator->() { return _ptr; }
  };
  class  PartialIRList;
  typedef PartialIRList* PartialIRList_ptr;

  class  PartialIRList : private VISResource {
  private:
    structPartialIR *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structPartialIR *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structPartialIR* _data);

    PartialIRList(::CORBA::ULong _max = 0);
    PartialIRList(::CORBA::ULong max, ::CORBA::ULong length,
                  structPartialIR *_data,
                  ::CORBA::Boolean release = (::CORBA::Boolean)0);
    PartialIRList(const PartialIRList&);
    virtual ~PartialIRList();

    PartialIRList& operator=(const PartialIRList&);
    PartialIRList& operator=(const PartialIRList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 structPartialIR *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structPartialIR *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structPartialIR* get_buffer() const;

    structPartialIR& operator[](::CORBA::ULong _index);
    const structPartialIR& operator[](::CORBA::ULong _index) const;

    static PartialIRList *_duplicate(PartialIRList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(PartialIRList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const PartialIRList&);
    friend VISistream& _marshal_out(VISistream&, PartialIRList&);

    friend VISostream& _marshal_in(VISostream& _strm, const PartialIRList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, PartialIRList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_PartialIRList;
  extern  ::CORBA::TypeCode_ptr _tc_PartialIRList_get();

   void _insert_into_any(::CORBA::Any& _a, const PartialIRList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, PartialIRList& _val);
  class  PartialIRList_out;

  class  PartialIRList_var {
    friend class PartialIRList_out;
     private:
    PartialIRList *_ptr;
     public:
    PartialIRList_var() : _ptr((PartialIRList*)NULL) {}
    PartialIRList_var(PartialIRList *_p) : _ptr(_p) {}
    PartialIRList_var(const PartialIRList_var& _var) :_ptr(PartialIRList::_duplicate(_var._ptr)){}
    virtual ~PartialIRList_var() { PartialIRList::_release(_ptr); }
    PartialIRList_var& operator=(PartialIRList* _p) {
      PartialIRList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    PartialIRList_var& operator=(const PartialIRList_var& _var) {
      PartialIRList::_release(_ptr);
      _ptr = PartialIRList::_duplicate(_var._ptr);
      return *this;
    }
    operator PartialIRList*() const { return _ptr; }

    PartialIRList* operator->() { return _ptr; }
    const PartialIRList* operator->() const { return _ptr; }

    operator PartialIRList&() { return *_ptr; }
    operator const PartialIRList&() const { return *_ptr; }

    const PartialIRList& in() const { return *_ptr; }
    PartialIRList& inout() { return *_ptr; }
    PartialIRList_ptr & out() {
      PartialIRList::_release(_ptr);
      _ptr = (PartialIRList *)NULL;
      return _ptr;
    }

    PartialIRList* _retn() {
      PartialIRList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (PartialIRList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const PartialIRList_var&);
    friend VISistream& _marshal_out(VISistream&, PartialIRList_var&);

    structPartialIR& operator[](::CORBA::ULong _index);
    const structPartialIR& operator[](::CORBA::ULong _index) const;

  };
  class  PartialIRList_out {
    private:
      PartialIRList_ptr& _ptr;
      static PartialIRList* _nil() { return (PartialIRList*)NULL; }

      void operator=(const PartialIRList_out&);
      void operator=(const PartialIRList_var&);
    public:
      PartialIRList_out(const PartialIRList_out& _o) : _ptr(_o._ptr) {}
      PartialIRList_out(PartialIRList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      PartialIRList_out(PartialIRList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      PartialIRList_out& operator=(PartialIRList* _p) {
        _ptr = _p;
        return *this;
      }
      operator PartialIRList_ptr&() { return _ptr; }
      PartialIRList_ptr& ptr() { return _ptr; }
      PartialIRList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structTEMIR
  struct  structTEMIR {

    ::CORBA::Long id;
    ::CORBA::Octet type;
    ::CORBA::LongLong sdt_date;
    ::CORBA::LongLong edt_date;
    ::CORBA::Octet dir;
    ::CORBA::String_var road_name;
    ::CORBA::Float up_point;
    ::CORBA::Float dn_point;
    ::CORBA::Long up_node_id;
    ::CORBA::Long dn_node_id;
    ::CORBA::Long up_site_id;
    ::CORBA::Long dn_site_id;
    ::CORBA::Octet loc_type;
    ::CORBA::Octet loc_code;
    ::CORBA::String_var loc_detail;
    ::CORBA::Octet veri_state;
    ::CORBA::String_var lane_blockage;
    ::CORBA::Long cause;
    ::CORBA::Boolean congt_status;
    ::CORBA::LongLong congt_sdt_date;
    ::CORBA::LongLong congt_edt_date;
    ::CORBA::Float q_end_point;
    ::CORBA::LongLong time_of_removal;
    ::CORBA::Octet type_detail;
    ::CORBA::Long display_link_id;
    ::CORBA::Long nb_of_veh;
    ::CORBA::Long important;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structTEMIR&);
    friend VISistream& _marshal_out(VISistream&, structTEMIR&);

    friend VISostream& _marshal_in(VISostream& _strm, const structTEMIR* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structTEMIR*& _obj);

  };
  typedef structTEMIR * structTEMIR_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structTEMIR;
  extern  ::CORBA::TypeCode_ptr _tc_structTEMIR_get();

   void _insert_into_any(::CORBA::Any& _a, const structTEMIR& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structTEMIR& _val);

  class  structTEMIR_out;

  class  structTEMIR_var {
    friend class structTEMIR_out;
  private:
    structTEMIR_ptr _ptr;
  public:
    structTEMIR_var() : _ptr((structTEMIR*)NULL) {}
    structTEMIR_var(structTEMIR *_p) : _ptr(_p) {}

    structTEMIR_var(const structTEMIR_var& _var) {
      _ptr = _var._ptr ? (new structTEMIR(*_var._ptr)) : (structTEMIR*)NULL;
    }

    virtual ~structTEMIR_var() { delete _ptr; }
    structTEMIR_var& operator=(structTEMIR* _p);
    structTEMIR_var& operator=(const structTEMIR_var& _var);
    operator structTEMIR*() const { return _ptr; }

    structTEMIR* operator->() { return _ptr; }
    const structTEMIR* operator->() const { return _ptr; }

    operator structTEMIR&() { return *_ptr; }
    operator const structTEMIR&() const { return *_ptr; }

    const structTEMIR& in() const { return *_ptr; }
    structTEMIR& inout() { return *_ptr; }
    structTEMIR_ptr& out() {
      delete _ptr;
      _ptr = (structTEMIR_ptr) NULL;
      return _ptr;
    }

    structTEMIR_ptr _retn() {
      structTEMIR_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structTEMIR_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structTEMIR_var&);
    friend VISistream& _marshal_out(VISistream&, structTEMIR_var&);
  };
  class  structTEMIR_out {
    private:
      structTEMIR_ptr& _ptr;
      static structTEMIR* _nil() { return (structTEMIR*)NULL; }

      void operator=(const structTEMIR_out&);
      void operator=(const structTEMIR_var&);
    public:
      structTEMIR_out(const structTEMIR_out& _o) : _ptr(_o._ptr) {}
      structTEMIR_out(structTEMIR_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structTEMIR_out(structTEMIR_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structTEMIR_out& operator=(structTEMIR* _p) {
        _ptr = _p;
        return *this;
      }
      operator structTEMIR_ptr&() { return _ptr; }
      structTEMIR_ptr& ptr() { return _ptr; }
      structTEMIR* operator->() { return _ptr; }
  };
  class  TEMIRList;
  typedef TEMIRList* TEMIRList_ptr;

  class  TEMIRList : private VISResource {
  private:
    structTEMIR *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structTEMIR *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structTEMIR* _data);

    TEMIRList(::CORBA::ULong _max = 0);
    TEMIRList(::CORBA::ULong max, ::CORBA::ULong length, structTEMIR *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    TEMIRList(const TEMIRList&);
    virtual ~TEMIRList();

    TEMIRList& operator=(const TEMIRList&);
    TEMIRList& operator=(const TEMIRList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, structTEMIR *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structTEMIR *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structTEMIR* get_buffer() const;

    structTEMIR& operator[](::CORBA::ULong _index);
    const structTEMIR& operator[](::CORBA::ULong _index) const;

    static TEMIRList *_duplicate(TEMIRList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(TEMIRList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const TEMIRList&);
    friend VISistream& _marshal_out(VISistream&, TEMIRList&);

    friend VISostream& _marshal_in(VISostream& _strm, const TEMIRList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, TEMIRList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_TEMIRList;
  extern  ::CORBA::TypeCode_ptr _tc_TEMIRList_get();

   void _insert_into_any(::CORBA::Any& _a, const TEMIRList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, TEMIRList& _val);
  class  TEMIRList_out;

  class  TEMIRList_var {
    friend class TEMIRList_out;
     private:
    TEMIRList *_ptr;
     public:
    TEMIRList_var() : _ptr((TEMIRList*)NULL) {}
    TEMIRList_var(TEMIRList *_p) : _ptr(_p) {}
    TEMIRList_var(const TEMIRList_var& _var) :_ptr(TEMIRList::_duplicate(_var._ptr)){}
    virtual ~TEMIRList_var() { TEMIRList::_release(_ptr); }
    TEMIRList_var& operator=(TEMIRList* _p) {
      TEMIRList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    TEMIRList_var& operator=(const TEMIRList_var& _var) {
      TEMIRList::_release(_ptr);
      _ptr = TEMIRList::_duplicate(_var._ptr);
      return *this;
    }
    operator TEMIRList*() const { return _ptr; }

    TEMIRList* operator->() { return _ptr; }
    const TEMIRList* operator->() const { return _ptr; }

    operator TEMIRList&() { return *_ptr; }
    operator const TEMIRList&() const { return *_ptr; }

    const TEMIRList& in() const { return *_ptr; }
    TEMIRList& inout() { return *_ptr; }
    TEMIRList_ptr & out() {
      TEMIRList::_release(_ptr);
      _ptr = (TEMIRList *)NULL;
      return _ptr;
    }

    TEMIRList* _retn() {
      TEMIRList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (TEMIRList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const TEMIRList_var&);
    friend VISistream& _marshal_out(VISistream&, TEMIRList_var&);

    structTEMIR& operator[](::CORBA::ULong _index);
    const structTEMIR& operator[](::CORBA::ULong _index) const;

  };
  class  TEMIRList_out {
    private:
      TEMIRList_ptr& _ptr;
      static TEMIRList* _nil() { return (TEMIRList*)NULL; }

      void operator=(const TEMIRList_out&);
      void operator=(const TEMIRList_var&);
    public:
      TEMIRList_out(const TEMIRList_out& _o) : _ptr(_o._ptr) {}
      TEMIRList_out(TEMIRList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      TEMIRList_out(TEMIRList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      TEMIRList_out& operator=(TEMIRList* _p) {
        _ptr = _p;
        return *this;
      }
      operator TEMIRList_ptr&() { return _ptr; }
      TEMIRList_ptr& ptr() { return _ptr; }
      TEMIRList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structSIMIR
  struct  structSIMIR {

    ::CORBA::Long id;
    ::CORBA::Octet type;
    ::CORBA::LongLong sdt_date;
    ::CORBA::LongLong edt_date;
    ::CORBA::Float up_point;
    ::CORBA::Float dn_point;
    ::CORBA::Long up_link_id;
    ::CORBA::Long dn_link_id;
    ::CORBA::Long up_node_id;
    ::CORBA::Long dn_node_id;
    ::CORBA::Octet loc_type;
    ::CORBA::Octet loc_code;
    ::CORBA::String_var road_name;
    ::CORBA::Octet veri_state;
    ::CORBA::String_var lane_blockage;
    ::CORBA::Float dist_to_link_upnode;
    ::CORBA::Boolean congt_status;
    ::CORBA::LongLong congt_sdt_date;
    ::CORBA::LongLong congt_edt_date;
    ::CORBA::Float q_end_point;
    ::CORBA::LongLong time_of_removal;
    ::CORBA::Octet type_detail;
    ::CORBA::Octet visibility;
    ::CORBA::Octet dir;
    ::CORBA::String_var loc_detail;
    ::CORBA::Long cause;
    ::CORBA::Long display_link_id;
    ::CORBA::Long nb_of_veh;
    ::CORBA::Long important;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structSIMIR&);
    friend VISistream& _marshal_out(VISistream&, structSIMIR&);

    friend VISostream& _marshal_in(VISostream& _strm, const structSIMIR* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structSIMIR*& _obj);

  };
  typedef structSIMIR * structSIMIR_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structSIMIR;
  extern  ::CORBA::TypeCode_ptr _tc_structSIMIR_get();

   void _insert_into_any(::CORBA::Any& _a, const structSIMIR& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structSIMIR& _val);

  class  structSIMIR_out;

  class  structSIMIR_var {
    friend class structSIMIR_out;
  private:
    structSIMIR_ptr _ptr;
  public:
    structSIMIR_var() : _ptr((structSIMIR*)NULL) {}
    structSIMIR_var(structSIMIR *_p) : _ptr(_p) {}

    structSIMIR_var(const structSIMIR_var& _var) {
      _ptr = _var._ptr ? (new structSIMIR(*_var._ptr)) : (structSIMIR*)NULL;
    }

    virtual ~structSIMIR_var() { delete _ptr; }
    structSIMIR_var& operator=(structSIMIR* _p);
    structSIMIR_var& operator=(const structSIMIR_var& _var);
    operator structSIMIR*() const { return _ptr; }

    structSIMIR* operator->() { return _ptr; }
    const structSIMIR* operator->() const { return _ptr; }

    operator structSIMIR&() { return *_ptr; }
    operator const structSIMIR&() const { return *_ptr; }

    const structSIMIR& in() const { return *_ptr; }
    structSIMIR& inout() { return *_ptr; }
    structSIMIR_ptr& out() {
      delete _ptr;
      _ptr = (structSIMIR_ptr) NULL;
      return _ptr;
    }

    structSIMIR_ptr _retn() {
      structSIMIR_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structSIMIR_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structSIMIR_var&);
    friend VISistream& _marshal_out(VISistream&, structSIMIR_var&);
  };
  class  structSIMIR_out {
    private:
      structSIMIR_ptr& _ptr;
      static structSIMIR* _nil() { return (structSIMIR*)NULL; }

      void operator=(const structSIMIR_out&);
      void operator=(const structSIMIR_var&);
    public:
      structSIMIR_out(const structSIMIR_out& _o) : _ptr(_o._ptr) {}
      structSIMIR_out(structSIMIR_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structSIMIR_out(structSIMIR_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structSIMIR_out& operator=(structSIMIR* _p) {
        _ptr = _p;
        return *this;
      }
      operator structSIMIR_ptr&() { return _ptr; }
      structSIMIR_ptr& ptr() { return _ptr; }
      structSIMIR* operator->() { return _ptr; }
  };
  // idl struct: itransport::structDisseIncident
  struct  structDisseIncident {

    ::CORBA::Long id;
    ::CORBA::Octet zone_id;
    ::CORBA::Octet type;
    ::CORBA::LongLong sdt_date;
    ::CORBA::LongLong edt_date;
    ::CORBA::Octet dir;
    ::CORBA::String_var road_name;
    ::CORBA::Float up_point;
    ::CORBA::Float dn_point;
    ::CORBA::Long up_link_id;
    ::CORBA::Long dn_link_id;
    ::CORBA::Double start_x_coor;
    ::CORBA::Double start_y_coor;
    ::CORBA::Double end_x_coor;
    ::CORBA::Double end_y_coor;
    ::CORBA::Long up_node_id;
    ::CORBA::Long dn_node_id;
    ::CORBA::String_var up_node_desc;
    ::CORBA::String_var dn_node_desc;
    ::CORBA::Long dist_to_upnode;
    ::CORBA::Octet loc_type;
    ::CORBA::Octet loc_code;
    ::CORBA::String_var loc_detail;
    ::CORBA::String_var lane_blockage;
    ::CORBA::Octet source;
    ::CORBA::Boolean congt_status;
    ::CORBA::LongLong congt_sdt_date;
    ::CORBA::LongLong congt_edt_date;
    ::CORBA::Float q_end_point;
    ::CORBA::Double q_end_x_coor;
    ::CORBA::Double q_end_y_coor;
    ::CORBA::LongLong time_of_removal;
    ::CORBA::Octet type_detail;
    ::CORBA::Long fatal_no;
    ::CORBA::Long serious_no;
    ::CORBA::Long slight_no;
    ::CORBA::String_var comments;
    ::CORBA::Octet veri_state;
    ::CORBA::LongLong dispatch_vrs;
    ::CORBA::LongLong dispatch_ltm;
    ::CORBA::Long display_link_id;
    ::CORBA::Long nb_of_veh;
    ::CORBA::Long important;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structDisseIncident&);
    friend VISistream& _marshal_out(VISistream&, structDisseIncident&);

    friend VISostream& _marshal_in(VISostream& _strm, const structDisseIncident* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structDisseIncident*& _obj);

  };
  typedef structDisseIncident * structDisseIncident_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structDisseIncident;
  extern  ::CORBA::TypeCode_ptr _tc_structDisseIncident_get();

   void _insert_into_any(::CORBA::Any& _a, const structDisseIncident& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structDisseIncident& _val);

  class  structDisseIncident_out;

  class  structDisseIncident_var {
    friend class structDisseIncident_out;
  private:
    structDisseIncident_ptr _ptr;
  public:
    structDisseIncident_var() : _ptr((structDisseIncident*)NULL) {}
    structDisseIncident_var(structDisseIncident *_p) : _ptr(_p) {}

    structDisseIncident_var(const structDisseIncident_var& _var) {
      _ptr = _var._ptr ? (new structDisseIncident(*_var._ptr)) : (structDisseIncident*)NULL;
    }

    virtual ~structDisseIncident_var() { delete _ptr; }
    structDisseIncident_var& operator=(structDisseIncident* _p);
    structDisseIncident_var& operator=(const structDisseIncident_var& _var);
    operator structDisseIncident*() const { return _ptr; }

    structDisseIncident* operator->() { return _ptr; }
    const structDisseIncident* operator->() const { return _ptr; }

    operator structDisseIncident&() { return *_ptr; }
    operator const structDisseIncident&() const { return *_ptr; }

    const structDisseIncident& in() const { return *_ptr; }
    structDisseIncident& inout() { return *_ptr; }
    structDisseIncident_ptr& out() {
      delete _ptr;
      _ptr = (structDisseIncident_ptr) NULL;
      return _ptr;
    }

    structDisseIncident_ptr _retn() {
      structDisseIncident_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structDisseIncident_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structDisseIncident_var&);
    friend VISistream& _marshal_out(VISistream&, structDisseIncident_var&);
  };
  class  structDisseIncident_out {
    private:
      structDisseIncident_ptr& _ptr;
      static structDisseIncident* _nil() { return (structDisseIncident*)NULL; }

      void operator=(const structDisseIncident_out&);
      void operator=(const structDisseIncident_var&);
    public:
      structDisseIncident_out(const structDisseIncident_out& _o) : _ptr(_o._ptr) {}
      structDisseIncident_out(structDisseIncident_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structDisseIncident_out(structDisseIncident_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structDisseIncident_out& operator=(structDisseIncident* _p) {
        _ptr = _p;
        return *this;
      }
      operator structDisseIncident_ptr&() { return _ptr; }
      structDisseIncident_ptr& ptr() { return _ptr; }
      structDisseIncident* operator->() { return _ptr; }
  };
  class  DisseIncidentList;
  typedef DisseIncidentList* DisseIncidentList_ptr;

  class  DisseIncidentList : private VISResource {
  private:
    structDisseIncident *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structDisseIncident *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structDisseIncident* _data);

    DisseIncidentList(::CORBA::ULong _max = 0);
    DisseIncidentList(::CORBA::ULong max, ::CORBA::ULong length,
                      structDisseIncident *_data,
                      ::CORBA::Boolean release = (::CORBA::Boolean)0);
    DisseIncidentList(const DisseIncidentList&);
    virtual ~DisseIncidentList();

    DisseIncidentList& operator=(const DisseIncidentList&);
    DisseIncidentList& operator=(const DisseIncidentList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 structDisseIncident *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structDisseIncident *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structDisseIncident* get_buffer() const;

    structDisseIncident& operator[](::CORBA::ULong _index);
    const structDisseIncident& operator[](::CORBA::ULong _index) const;

    static DisseIncidentList *_duplicate(DisseIncidentList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(DisseIncidentList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const DisseIncidentList&);
    friend VISistream& _marshal_out(VISistream&, DisseIncidentList&);

    friend VISostream& _marshal_in(VISostream& _strm, const DisseIncidentList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, DisseIncidentList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_DisseIncidentList;
  extern  ::CORBA::TypeCode_ptr _tc_DisseIncidentList_get();

   void _insert_into_any(::CORBA::Any& _a, const DisseIncidentList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, DisseIncidentList& _val);
  class  DisseIncidentList_out;

  class  DisseIncidentList_var {
    friend class DisseIncidentList_out;
     private:
    DisseIncidentList *_ptr;
     public:
    DisseIncidentList_var() : _ptr((DisseIncidentList*)NULL) {}
    DisseIncidentList_var(DisseIncidentList *_p) : _ptr(_p) {}
    DisseIncidentList_var(const DisseIncidentList_var& _var) :_ptr(DisseIncidentList::_duplicate(_var._ptr)){}
    virtual ~DisseIncidentList_var() { DisseIncidentList::_release(_ptr); }
    DisseIncidentList_var& operator=(DisseIncidentList* _p) {
      DisseIncidentList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    DisseIncidentList_var& operator=(const DisseIncidentList_var& _var) {
      DisseIncidentList::_release(_ptr);
      _ptr = DisseIncidentList::_duplicate(_var._ptr);
      return *this;
    }
    operator DisseIncidentList*() const { return _ptr; }

    DisseIncidentList* operator->() { return _ptr; }
    const DisseIncidentList* operator->() const { return _ptr; }

    operator DisseIncidentList&() { return *_ptr; }
    operator const DisseIncidentList&() const { return *_ptr; }

    const DisseIncidentList& in() const { return *_ptr; }
    DisseIncidentList& inout() { return *_ptr; }
    DisseIncidentList_ptr & out() {
      DisseIncidentList::_release(_ptr);
      _ptr = (DisseIncidentList *)NULL;
      return _ptr;
    }

    DisseIncidentList* _retn() {
      DisseIncidentList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (DisseIncidentList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const DisseIncidentList_var&);
    friend VISistream& _marshal_out(VISistream&, DisseIncidentList_var&);

    structDisseIncident& operator[](::CORBA::ULong _index);
    const structDisseIncident& operator[](::CORBA::ULong _index) const;

  };
  class  DisseIncidentList_out {
    private:
      DisseIncidentList_ptr& _ptr;
      static DisseIncidentList* _nil() { return (DisseIncidentList*)NULL; }

      void operator=(const DisseIncidentList_out&);
      void operator=(const DisseIncidentList_var&);
    public:
      DisseIncidentList_out(const DisseIncidentList_out& _o) : _ptr(_o._ptr) {}
      DisseIncidentList_out(DisseIncidentList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      DisseIncidentList_out(DisseIncidentList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      DisseIncidentList_out& operator=(DisseIncidentList* _p) {
        _ptr = _p;
        return *this;
      }
      operator DisseIncidentList_ptr&() { return _ptr; }
      DisseIncidentList_ptr& ptr() { return _ptr; }
      DisseIncidentList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structGlideAlarm
  struct  structGlideAlarm {

    ::CORBA::String_var alarm_id;
    ::CORBA::Long node_id;
    ::CORBA::LongLong start_date;
    ::CORBA::LongLong end_date;
    ::CORBA::Long status;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structGlideAlarm&);
    friend VISistream& _marshal_out(VISistream&, structGlideAlarm&);

    friend VISostream& _marshal_in(VISostream& _strm, const structGlideAlarm* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structGlideAlarm*& _obj);

  };
  typedef structGlideAlarm * structGlideAlarm_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structGlideAlarm;
  extern  ::CORBA::TypeCode_ptr _tc_structGlideAlarm_get();

   void _insert_into_any(::CORBA::Any& _a, const structGlideAlarm& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structGlideAlarm& _val);

  class  structGlideAlarm_out;

  class  structGlideAlarm_var {
    friend class structGlideAlarm_out;
  private:
    structGlideAlarm_ptr _ptr;
  public:
    structGlideAlarm_var() : _ptr((structGlideAlarm*)NULL) {}
    structGlideAlarm_var(structGlideAlarm *_p) : _ptr(_p) {}

    structGlideAlarm_var(const structGlideAlarm_var& _var) {
      _ptr = _var._ptr ? (new structGlideAlarm(*_var._ptr)) : (structGlideAlarm*)NULL;
    }

    virtual ~structGlideAlarm_var() { delete _ptr; }
    structGlideAlarm_var& operator=(structGlideAlarm* _p);
    structGlideAlarm_var& operator=(const structGlideAlarm_var& _var);
    operator structGlideAlarm*() const { return _ptr; }

    structGlideAlarm* operator->() { return _ptr; }
    const structGlideAlarm* operator->() const { return _ptr; }

    operator structGlideAlarm&() { return *_ptr; }
    operator const structGlideAlarm&() const { return *_ptr; }

    const structGlideAlarm& in() const { return *_ptr; }
    structGlideAlarm& inout() { return *_ptr; }
    structGlideAlarm_ptr& out() {
      delete _ptr;
      _ptr = (structGlideAlarm_ptr) NULL;
      return _ptr;
    }

    structGlideAlarm_ptr _retn() {
      structGlideAlarm_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structGlideAlarm_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structGlideAlarm_var&);
    friend VISistream& _marshal_out(VISistream&, structGlideAlarm_var&);
  };
  class  structGlideAlarm_out {
    private:
      structGlideAlarm_ptr& _ptr;
      static structGlideAlarm* _nil() { return (structGlideAlarm*)NULL; }

      void operator=(const structGlideAlarm_out&);
      void operator=(const structGlideAlarm_var&);
    public:
      structGlideAlarm_out(const structGlideAlarm_out& _o) : _ptr(_o._ptr) {}
      structGlideAlarm_out(structGlideAlarm_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structGlideAlarm_out(structGlideAlarm_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structGlideAlarm_out& operator=(structGlideAlarm* _p) {
        _ptr = _p;
        return *this;
      }
      operator structGlideAlarm_ptr&() { return _ptr; }
      structGlideAlarm_ptr& ptr() { return _ptr; }
      structGlideAlarm* operator->() { return _ptr; }
  };
  class  GlideAlarmList;
  typedef GlideAlarmList* GlideAlarmList_ptr;

  class  GlideAlarmList : private VISResource {
  private:
    structGlideAlarm *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structGlideAlarm *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structGlideAlarm* _data);

    GlideAlarmList(::CORBA::ULong _max = 0);
    GlideAlarmList(::CORBA::ULong max, ::CORBA::ULong length,
                   structGlideAlarm *_data,
                   ::CORBA::Boolean release = (::CORBA::Boolean)0);
    GlideAlarmList(const GlideAlarmList&);
    virtual ~GlideAlarmList();

    GlideAlarmList& operator=(const GlideAlarmList&);
    GlideAlarmList& operator=(const GlideAlarmList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 structGlideAlarm *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structGlideAlarm *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structGlideAlarm* get_buffer() const;

    structGlideAlarm& operator[](::CORBA::ULong _index);
    const structGlideAlarm& operator[](::CORBA::ULong _index) const;

    static GlideAlarmList *_duplicate(GlideAlarmList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(GlideAlarmList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const GlideAlarmList&);
    friend VISistream& _marshal_out(VISistream&, GlideAlarmList&);

    friend VISostream& _marshal_in(VISostream& _strm, const GlideAlarmList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, GlideAlarmList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_GlideAlarmList;
  extern  ::CORBA::TypeCode_ptr _tc_GlideAlarmList_get();

   void _insert_into_any(::CORBA::Any& _a, const GlideAlarmList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, GlideAlarmList& _val);
  class  GlideAlarmList_out;

  class  GlideAlarmList_var {
    friend class GlideAlarmList_out;
     private:
    GlideAlarmList *_ptr;
     public:
    GlideAlarmList_var() : _ptr((GlideAlarmList*)NULL) {}
    GlideAlarmList_var(GlideAlarmList *_p) : _ptr(_p) {}
    GlideAlarmList_var(const GlideAlarmList_var& _var) :_ptr(GlideAlarmList::_duplicate(_var._ptr)){}
    virtual ~GlideAlarmList_var() { GlideAlarmList::_release(_ptr); }
    GlideAlarmList_var& operator=(GlideAlarmList* _p) {
      GlideAlarmList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    GlideAlarmList_var& operator=(const GlideAlarmList_var& _var) {
      GlideAlarmList::_release(_ptr);
      _ptr = GlideAlarmList::_duplicate(_var._ptr);
      return *this;
    }
    operator GlideAlarmList*() const { return _ptr; }

    GlideAlarmList* operator->() { return _ptr; }
    const GlideAlarmList* operator->() const { return _ptr; }

    operator GlideAlarmList&() { return *_ptr; }
    operator const GlideAlarmList&() const { return *_ptr; }

    const GlideAlarmList& in() const { return *_ptr; }
    GlideAlarmList& inout() { return *_ptr; }
    GlideAlarmList_ptr & out() {
      GlideAlarmList::_release(_ptr);
      _ptr = (GlideAlarmList *)NULL;
      return _ptr;
    }

    GlideAlarmList* _retn() {
      GlideAlarmList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (GlideAlarmList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const GlideAlarmList_var&);
    friend VISistream& _marshal_out(VISistream&, GlideAlarmList_var&);

    structGlideAlarm& operator[](::CORBA::ULong _index);
    const structGlideAlarm& operator[](::CORBA::ULong _index) const;

  };
  class  GlideAlarmList_out {
    private:
      GlideAlarmList_ptr& _ptr;
      static GlideAlarmList* _nil() { return (GlideAlarmList*)NULL; }

      void operator=(const GlideAlarmList_out&);
      void operator=(const GlideAlarmList_var&);
    public:
      GlideAlarmList_out(const GlideAlarmList_out& _o) : _ptr(_o._ptr) {}
      GlideAlarmList_out(GlideAlarmList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      GlideAlarmList_out(GlideAlarmList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      GlideAlarmList_out& operator=(GlideAlarmList* _p) {
        _ptr = _p;
        return *this;
      }
      operator GlideAlarmList_ptr&() { return _ptr; }
      GlideAlarmList_ptr& ptr() { return _ptr; }
      GlideAlarmList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structGlideAlarmDissem
  struct  structGlideAlarmDissem {

    ::CORBA::String_var alarm_id;
    ::CORBA::Long node_id;
    ::CORBA::LongLong start_date;
    ::CORBA::LongLong end_date;
    ::CORBA::Long status;
    ::CORBA::Double x_coor;
    ::CORBA::Double y_coor;
    ::CORBA::String_var road_name;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structGlideAlarmDissem&);
    friend VISistream& _marshal_out(VISistream&, structGlideAlarmDissem&);

    friend VISostream& _marshal_in(VISostream& _strm, const structGlideAlarmDissem* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structGlideAlarmDissem*& _obj);

  };
  typedef structGlideAlarmDissem * structGlideAlarmDissem_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structGlideAlarmDissem;
  extern  ::CORBA::TypeCode_ptr _tc_structGlideAlarmDissem_get();

   void _insert_into_any(::CORBA::Any& _a, const structGlideAlarmDissem& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structGlideAlarmDissem& _val);

  class  structGlideAlarmDissem_out;

  class  structGlideAlarmDissem_var {
    friend class structGlideAlarmDissem_out;
  private:
    structGlideAlarmDissem_ptr _ptr;
  public:
    structGlideAlarmDissem_var() : _ptr((structGlideAlarmDissem*)NULL) {}
    structGlideAlarmDissem_var(structGlideAlarmDissem *_p) : _ptr(_p) {}

    structGlideAlarmDissem_var(const structGlideAlarmDissem_var& _var) {
      _ptr = _var._ptr ? (new structGlideAlarmDissem(*_var._ptr)) : (structGlideAlarmDissem*)NULL;
    }

    virtual ~structGlideAlarmDissem_var() { delete _ptr; }
    structGlideAlarmDissem_var& operator=(structGlideAlarmDissem* _p);
    structGlideAlarmDissem_var& operator=(const structGlideAlarmDissem_var& _var);
    operator structGlideAlarmDissem*() const { return _ptr; }

    structGlideAlarmDissem* operator->() { return _ptr; }
    const structGlideAlarmDissem* operator->() const { return _ptr; }

    operator structGlideAlarmDissem&() { return *_ptr; }
    operator const structGlideAlarmDissem&() const { return *_ptr; }

    const structGlideAlarmDissem& in() const { return *_ptr; }
    structGlideAlarmDissem& inout() { return *_ptr; }
    structGlideAlarmDissem_ptr& out() {
      delete _ptr;
      _ptr = (structGlideAlarmDissem_ptr) NULL;
      return _ptr;
    }

    structGlideAlarmDissem_ptr _retn() {
      structGlideAlarmDissem_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structGlideAlarmDissem_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structGlideAlarmDissem_var&);
    friend VISistream& _marshal_out(VISistream&, structGlideAlarmDissem_var&);
  };
  class  structGlideAlarmDissem_out {
    private:
      structGlideAlarmDissem_ptr& _ptr;
      static structGlideAlarmDissem* _nil() { return (structGlideAlarmDissem*)NULL; }

      void operator=(const structGlideAlarmDissem_out&);
      void operator=(const structGlideAlarmDissem_var&);
    public:
      structGlideAlarmDissem_out(const structGlideAlarmDissem_out& _o) : _ptr(_o._ptr) {}
      structGlideAlarmDissem_out(structGlideAlarmDissem_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structGlideAlarmDissem_out(structGlideAlarmDissem_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structGlideAlarmDissem_out& operator=(structGlideAlarmDissem* _p) {
        _ptr = _p;
        return *this;
      }
      operator structGlideAlarmDissem_ptr&() { return _ptr; }
      structGlideAlarmDissem_ptr& ptr() { return _ptr; }
      structGlideAlarmDissem* operator->() { return _ptr; }
  };
  class  GlideAlarmDissemList;
  typedef GlideAlarmDissemList* GlideAlarmDissemList_ptr;

  class  GlideAlarmDissemList : private VISResource {
  private:
    structGlideAlarmDissem *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structGlideAlarmDissem *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structGlideAlarmDissem* _data);

    GlideAlarmDissemList(::CORBA::ULong _max = 0);
    GlideAlarmDissemList(::CORBA::ULong max, ::CORBA::ULong length,
                         structGlideAlarmDissem *_data,
                         ::CORBA::Boolean release = (::CORBA::Boolean)0);
    GlideAlarmDissemList(const GlideAlarmDissemList&);
    virtual ~GlideAlarmDissemList();

    GlideAlarmDissemList& operator=(const GlideAlarmDissemList&);
    GlideAlarmDissemList& operator=(const GlideAlarmDissemList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 structGlideAlarmDissem *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structGlideAlarmDissem *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structGlideAlarmDissem* get_buffer() const;

    structGlideAlarmDissem& operator[](::CORBA::ULong _index);
    const structGlideAlarmDissem& operator[](::CORBA::ULong _index) const;

    static GlideAlarmDissemList *_duplicate(GlideAlarmDissemList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(GlideAlarmDissemList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const GlideAlarmDissemList&);
    friend VISistream& _marshal_out(VISistream&, GlideAlarmDissemList&);

    friend VISostream& _marshal_in(VISostream& _strm, const GlideAlarmDissemList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, GlideAlarmDissemList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_GlideAlarmDissemList;
  extern  ::CORBA::TypeCode_ptr _tc_GlideAlarmDissemList_get();

   void _insert_into_any(::CORBA::Any& _a, const GlideAlarmDissemList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, GlideAlarmDissemList& _val);
  class  GlideAlarmDissemList_out;

  class  GlideAlarmDissemList_var {
    friend class GlideAlarmDissemList_out;
     private:
    GlideAlarmDissemList *_ptr;
     public:
    GlideAlarmDissemList_var() : _ptr((GlideAlarmDissemList*)NULL) {}
    GlideAlarmDissemList_var(GlideAlarmDissemList *_p) : _ptr(_p) {}
    GlideAlarmDissemList_var(const GlideAlarmDissemList_var& _var) :_ptr(GlideAlarmDissemList::_duplicate(_var._ptr)){}
    virtual ~GlideAlarmDissemList_var() { GlideAlarmDissemList::_release(_ptr); }
    GlideAlarmDissemList_var& operator=(GlideAlarmDissemList* _p) {
      GlideAlarmDissemList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    GlideAlarmDissemList_var& operator=(const GlideAlarmDissemList_var& _var) {
      GlideAlarmDissemList::_release(_ptr);
      _ptr = GlideAlarmDissemList::_duplicate(_var._ptr);
      return *this;
    }
    operator GlideAlarmDissemList*() const { return _ptr; }

    GlideAlarmDissemList* operator->() { return _ptr; }
    const GlideAlarmDissemList* operator->() const { return _ptr; }

    operator GlideAlarmDissemList&() { return *_ptr; }
    operator const GlideAlarmDissemList&() const { return *_ptr; }

    const GlideAlarmDissemList& in() const { return *_ptr; }
    GlideAlarmDissemList& inout() { return *_ptr; }
    GlideAlarmDissemList_ptr & out() {
      GlideAlarmDissemList::_release(_ptr);
      _ptr = (GlideAlarmDissemList *)NULL;
      return _ptr;
    }

    GlideAlarmDissemList* _retn() {
      GlideAlarmDissemList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (GlideAlarmDissemList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const GlideAlarmDissemList_var&);
    friend VISistream& _marshal_out(VISistream&, GlideAlarmDissemList_var&);

    structGlideAlarmDissem& operator[](::CORBA::ULong _index);
    const structGlideAlarmDissem& operator[](::CORBA::ULong _index) const;

  };
  class  GlideAlarmDissemList_out {
    private:
      GlideAlarmDissemList_ptr& _ptr;
      static GlideAlarmDissemList* _nil() { return (GlideAlarmDissemList*)NULL; }

      void operator=(const GlideAlarmDissemList_out&);
      void operator=(const GlideAlarmDissemList_var&);
    public:
      GlideAlarmDissemList_out(const GlideAlarmDissemList_out& _o) : _ptr(_o._ptr) {}
      GlideAlarmDissemList_out(GlideAlarmDissemList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      GlideAlarmDissemList_out(GlideAlarmDissemList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      GlideAlarmDissemList_out& operator=(GlideAlarmDissemList* _p) {
        _ptr = _p;
        return *this;
      }
      operator GlideAlarmDissemList_ptr&() { return _ptr; }
      GlideAlarmDissemList_ptr& ptr() { return _ptr; }
      GlideAlarmDissemList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structPoint
  struct  structPoint {

    ::CORBA::Double x_coor;
    ::CORBA::Double y_corr;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structPoint&);
    friend VISistream& _marshal_out(VISistream&, structPoint&);

    friend VISostream& _marshal_in(VISostream& _strm, const structPoint* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structPoint*& _obj);

  };
  typedef structPoint * structPoint_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structPoint;
  extern  ::CORBA::TypeCode_ptr _tc_structPoint_get();

   void _insert_into_any(::CORBA::Any& _a, const structPoint& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structPoint& _val);

  class  structPoint_var {
  private:
    structPoint_ptr _ptr;
  public:
    structPoint_var() : _ptr((structPoint*)NULL) {}
    structPoint_var(structPoint *_p) : _ptr(_p) {}

    structPoint_var(const structPoint_var& _var) {
      _ptr = _var._ptr ? (new structPoint(*_var._ptr)) : (structPoint*)NULL;
    }

    virtual ~structPoint_var() { delete _ptr; }
    structPoint_var& operator=(structPoint* _p);
    structPoint_var& operator=(const structPoint_var& _var);
    operator structPoint*() const { return _ptr; }

    structPoint* operator->() { return _ptr; }
    const structPoint* operator->() const { return _ptr; }

    operator structPoint&() { return *_ptr; }
    operator const structPoint&() const { return *_ptr; }

    const structPoint& in() const { return *_ptr; }
    structPoint& inout() { return *_ptr; }
    structPoint& out() { return *_ptr; }
    structPoint _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const structPoint_var&);
    friend VISistream& _marshal_out(VISistream&, structPoint_var&);
  };
  typedef structPoint& structPoint_out;
  class  PointList;
  typedef PointList* PointList_ptr;

  class  PointList : private VISResource {
  private:
    structPoint *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structPoint *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structPoint* _data);

    PointList(::CORBA::ULong _max = 0);
    PointList(::CORBA::ULong max, ::CORBA::ULong length, structPoint *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    PointList(const PointList&);
    virtual ~PointList();

    PointList& operator=(const PointList&);
    PointList& operator=(const PointList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, structPoint *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structPoint *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structPoint* get_buffer() const;

    structPoint& operator[](::CORBA::ULong _index);
    const structPoint& operator[](::CORBA::ULong _index) const;

    static PointList *_duplicate(PointList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(PointList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const PointList&);
    friend VISistream& _marshal_out(VISistream&, PointList&);

    friend VISostream& _marshal_in(VISostream& _strm, const PointList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, PointList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_PointList;
  extern  ::CORBA::TypeCode_ptr _tc_PointList_get();

   void _insert_into_any(::CORBA::Any& _a, const PointList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, PointList& _val);
  class  PointList_out;

  class  PointList_var {
    friend class PointList_out;
     private:
    PointList *_ptr;
     public:
    PointList_var() : _ptr((PointList*)NULL) {}
    PointList_var(PointList *_p) : _ptr(_p) {}
    PointList_var(const PointList_var& _var) :_ptr(PointList::_duplicate(_var._ptr)){}
    virtual ~PointList_var() { PointList::_release(_ptr); }
    PointList_var& operator=(PointList* _p) {
      PointList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    PointList_var& operator=(const PointList_var& _var) {
      PointList::_release(_ptr);
      _ptr = PointList::_duplicate(_var._ptr);
      return *this;
    }
    operator PointList*() const { return _ptr; }

    PointList* operator->() { return _ptr; }
    const PointList* operator->() const { return _ptr; }

    operator PointList&() { return *_ptr; }
    operator const PointList&() const { return *_ptr; }

    const PointList& in() const { return *_ptr; }
    PointList& inout() { return *_ptr; }
    PointList_ptr & out() {
      PointList::_release(_ptr);
      _ptr = (PointList *)NULL;
      return _ptr;
    }

    PointList* _retn() {
      PointList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (PointList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const PointList_var&);
    friend VISistream& _marshal_out(VISistream&, PointList_var&);

    structPoint& operator[](::CORBA::ULong _index);
    const structPoint& operator[](::CORBA::ULong _index) const;

  };
  class  PointList_out {
    private:
      PointList_ptr& _ptr;
      static PointList* _nil() { return (PointList*)NULL; }

      void operator=(const PointList_out&);
      void operator=(const PointList_var&);
    public:
      PointList_out(const PointList_out& _o) : _ptr(_o._ptr) {}
      PointList_out(PointList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      PointList_out(PointList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      PointList_out& operator=(PointList* _p) {
        _ptr = _p;
        return *this;
      }
      operator PointList_ptr&() { return _ptr; }
      PointList_ptr& ptr() { return _ptr; }
      PointList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structIPCmd
  struct  structIPCmd {

    ::CORBA::Long cmd_id;
    ::CORBA::String_var sys_id;
    ::CORBA::String_var eqt_ctrl_type;
    ::CORBA::String_var eqt_site_id;
    ::CORBA::String_var cmd_parameter_list;
    ::CORBA::String_var eqt_ope_status;
    ::CORBA::String_var eqt_tagging_status;
    ::CORBA::String_var cmd_status;
    ::CORBA::Long ack;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structIPCmd&);
    friend VISistream& _marshal_out(VISistream&, structIPCmd&);

    friend VISostream& _marshal_in(VISostream& _strm, const structIPCmd* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structIPCmd*& _obj);

  };
  typedef structIPCmd * structIPCmd_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structIPCmd;
  extern  ::CORBA::TypeCode_ptr _tc_structIPCmd_get();

   void _insert_into_any(::CORBA::Any& _a, const structIPCmd& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structIPCmd& _val);

  class  structIPCmd_out;

  class  structIPCmd_var {
    friend class structIPCmd_out;
  private:
    structIPCmd_ptr _ptr;
  public:
    structIPCmd_var() : _ptr((structIPCmd*)NULL) {}
    structIPCmd_var(structIPCmd *_p) : _ptr(_p) {}

    structIPCmd_var(const structIPCmd_var& _var) {
      _ptr = _var._ptr ? (new structIPCmd(*_var._ptr)) : (structIPCmd*)NULL;
    }

    virtual ~structIPCmd_var() { delete _ptr; }
    structIPCmd_var& operator=(structIPCmd* _p);
    structIPCmd_var& operator=(const structIPCmd_var& _var);
    operator structIPCmd*() const { return _ptr; }

    structIPCmd* operator->() { return _ptr; }
    const structIPCmd* operator->() const { return _ptr; }

    operator structIPCmd&() { return *_ptr; }
    operator const structIPCmd&() const { return *_ptr; }

    const structIPCmd& in() const { return *_ptr; }
    structIPCmd& inout() { return *_ptr; }
    structIPCmd_ptr& out() {
      delete _ptr;
      _ptr = (structIPCmd_ptr) NULL;
      return _ptr;
    }

    structIPCmd_ptr _retn() {
      structIPCmd_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structIPCmd_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structIPCmd_var&);
    friend VISistream& _marshal_out(VISistream&, structIPCmd_var&);
  };
  class  structIPCmd_out {
    private:
      structIPCmd_ptr& _ptr;
      static structIPCmd* _nil() { return (structIPCmd*)NULL; }

      void operator=(const structIPCmd_out&);
      void operator=(const structIPCmd_var&);
    public:
      structIPCmd_out(const structIPCmd_out& _o) : _ptr(_o._ptr) {}
      structIPCmd_out(structIPCmd_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structIPCmd_out(structIPCmd_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structIPCmd_out& operator=(structIPCmd* _p) {
        _ptr = _p;
        return *this;
      }
      operator structIPCmd_ptr&() { return _ptr; }
      structIPCmd_ptr& ptr() { return _ptr; }
      structIPCmd* operator->() { return _ptr; }
  };
  class  IPCmdList;
  typedef IPCmdList* IPCmdList_ptr;

  class  IPCmdList : private VISResource {
  private:
    structIPCmd *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structIPCmd *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structIPCmd* _data);

    IPCmdList(::CORBA::ULong _max = 0);
    IPCmdList(::CORBA::ULong max, ::CORBA::ULong length, structIPCmd *_data,
              ::CORBA::Boolean release = (::CORBA::Boolean)0);
    IPCmdList(const IPCmdList&);
    virtual ~IPCmdList();

    IPCmdList& operator=(const IPCmdList&);
    IPCmdList& operator=(const IPCmdList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len, structIPCmd *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structIPCmd *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structIPCmd* get_buffer() const;

    structIPCmd& operator[](::CORBA::ULong _index);
    const structIPCmd& operator[](::CORBA::ULong _index) const;

    static IPCmdList *_duplicate(IPCmdList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(IPCmdList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const IPCmdList&);
    friend VISistream& _marshal_out(VISistream&, IPCmdList&);

    friend VISostream& _marshal_in(VISostream& _strm, const IPCmdList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, IPCmdList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_IPCmdList;
  extern  ::CORBA::TypeCode_ptr _tc_IPCmdList_get();

   void _insert_into_any(::CORBA::Any& _a, const IPCmdList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, IPCmdList& _val);
  class  IPCmdList_out;

  class  IPCmdList_var {
    friend class IPCmdList_out;
     private:
    IPCmdList *_ptr;
     public:
    IPCmdList_var() : _ptr((IPCmdList*)NULL) {}
    IPCmdList_var(IPCmdList *_p) : _ptr(_p) {}
    IPCmdList_var(const IPCmdList_var& _var) :_ptr(IPCmdList::_duplicate(_var._ptr)){}
    virtual ~IPCmdList_var() { IPCmdList::_release(_ptr); }
    IPCmdList_var& operator=(IPCmdList* _p) {
      IPCmdList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    IPCmdList_var& operator=(const IPCmdList_var& _var) {
      IPCmdList::_release(_ptr);
      _ptr = IPCmdList::_duplicate(_var._ptr);
      return *this;
    }
    operator IPCmdList*() const { return _ptr; }

    IPCmdList* operator->() { return _ptr; }
    const IPCmdList* operator->() const { return _ptr; }

    operator IPCmdList&() { return *_ptr; }
    operator const IPCmdList&() const { return *_ptr; }

    const IPCmdList& in() const { return *_ptr; }
    IPCmdList& inout() { return *_ptr; }
    IPCmdList_ptr & out() {
      IPCmdList::_release(_ptr);
      _ptr = (IPCmdList *)NULL;
      return _ptr;
    }

    IPCmdList* _retn() {
      IPCmdList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (IPCmdList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const IPCmdList_var&);
    friend VISistream& _marshal_out(VISistream&, IPCmdList_var&);

    structIPCmd& operator[](::CORBA::ULong _index);
    const structIPCmd& operator[](::CORBA::ULong _index) const;

  };
  class  IPCmdList_out {
    private:
      IPCmdList_ptr& _ptr;
      static IPCmdList* _nil() { return (IPCmdList*)NULL; }

      void operator=(const IPCmdList_out&);
      void operator=(const IPCmdList_var&);
    public:
      IPCmdList_out(const IPCmdList_out& _o) : _ptr(_o._ptr) {}
      IPCmdList_out(IPCmdList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      IPCmdList_out(IPCmdList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      IPCmdList_out& operator=(IPCmdList* _p) {
        _ptr = _p;
        return *this;
      }
      operator IPCmdList_ptr&() { return _ptr; }
      IPCmdList_ptr& ptr() { return _ptr; }
      IPCmdList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structAIDTrafficAlert
  struct  structAIDTrafficAlert {

    ::CORBA::Long aid_segment_id;
    ::CORBA::LongLong det_time;
    ::CORBA::Boolean eway_flag;
    ::CORBA::Long start_point;
    ::CORBA::Long end_point;
    ::CORBA::Short duration;
    ::CORBA::String_var road_name;
    ::CORBA::Float start_km;
    ::CORBA::Float end_km;
    ::CORBA::Short eway_dir;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structAIDTrafficAlert&);
    friend VISistream& _marshal_out(VISistream&, structAIDTrafficAlert&);

    friend VISostream& _marshal_in(VISostream& _strm, const structAIDTrafficAlert* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structAIDTrafficAlert*& _obj);

  };
  typedef structAIDTrafficAlert * structAIDTrafficAlert_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structAIDTrafficAlert;
  extern  ::CORBA::TypeCode_ptr _tc_structAIDTrafficAlert_get();

   void _insert_into_any(::CORBA::Any& _a, const structAIDTrafficAlert& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structAIDTrafficAlert& _val);

  class  structAIDTrafficAlert_out;

  class  structAIDTrafficAlert_var {
    friend class structAIDTrafficAlert_out;
  private:
    structAIDTrafficAlert_ptr _ptr;
  public:
    structAIDTrafficAlert_var() : _ptr((structAIDTrafficAlert*)NULL) {}
    structAIDTrafficAlert_var(structAIDTrafficAlert *_p) : _ptr(_p) {}

    structAIDTrafficAlert_var(const structAIDTrafficAlert_var& _var) {
      _ptr = _var._ptr ? (new structAIDTrafficAlert(*_var._ptr)) : (structAIDTrafficAlert*)NULL;
    }

    virtual ~structAIDTrafficAlert_var() { delete _ptr; }
    structAIDTrafficAlert_var& operator=(structAIDTrafficAlert* _p);
    structAIDTrafficAlert_var& operator=(const structAIDTrafficAlert_var& _var);
    operator structAIDTrafficAlert*() const { return _ptr; }

    structAIDTrafficAlert* operator->() { return _ptr; }
    const structAIDTrafficAlert* operator->() const { return _ptr; }

    operator structAIDTrafficAlert&() { return *_ptr; }
    operator const structAIDTrafficAlert&() const { return *_ptr; }

    const structAIDTrafficAlert& in() const { return *_ptr; }
    structAIDTrafficAlert& inout() { return *_ptr; }
    structAIDTrafficAlert_ptr& out() {
      delete _ptr;
      _ptr = (structAIDTrafficAlert_ptr) NULL;
      return _ptr;
    }

    structAIDTrafficAlert_ptr _retn() {
      structAIDTrafficAlert_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structAIDTrafficAlert_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structAIDTrafficAlert_var&);
    friend VISistream& _marshal_out(VISistream&, structAIDTrafficAlert_var&);
  };
  class  structAIDTrafficAlert_out {
    private:
      structAIDTrafficAlert_ptr& _ptr;
      static structAIDTrafficAlert* _nil() { return (structAIDTrafficAlert*)NULL; }

      void operator=(const structAIDTrafficAlert_out&);
      void operator=(const structAIDTrafficAlert_var&);
    public:
      structAIDTrafficAlert_out(const structAIDTrafficAlert_out& _o) : _ptr(_o._ptr) {}
      structAIDTrafficAlert_out(structAIDTrafficAlert_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structAIDTrafficAlert_out(structAIDTrafficAlert_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structAIDTrafficAlert_out& operator=(structAIDTrafficAlert* _p) {
        _ptr = _p;
        return *this;
      }
      operator structAIDTrafficAlert_ptr&() { return _ptr; }
      structAIDTrafficAlert_ptr& ptr() { return _ptr; }
      structAIDTrafficAlert* operator->() { return _ptr; }
  };
  class  AIDTrafficAlertList;
  typedef AIDTrafficAlertList* AIDTrafficAlertList_ptr;

  class  AIDTrafficAlertList : private VISResource {
  private:
    structAIDTrafficAlert *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structAIDTrafficAlert *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structAIDTrafficAlert* _data);

    AIDTrafficAlertList(::CORBA::ULong _max = 0);
    AIDTrafficAlertList(::CORBA::ULong max, ::CORBA::ULong length,
                        structAIDTrafficAlert *_data,
                        ::CORBA::Boolean release = (::CORBA::Boolean)0);
    AIDTrafficAlertList(const AIDTrafficAlertList&);
    virtual ~AIDTrafficAlertList();

    AIDTrafficAlertList& operator=(const AIDTrafficAlertList&);
    AIDTrafficAlertList& operator=(const AIDTrafficAlertList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 structAIDTrafficAlert *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structAIDTrafficAlert *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structAIDTrafficAlert* get_buffer() const;

    structAIDTrafficAlert& operator[](::CORBA::ULong _index);
    const structAIDTrafficAlert& operator[](::CORBA::ULong _index) const;

    static AIDTrafficAlertList *_duplicate(AIDTrafficAlertList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(AIDTrafficAlertList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const AIDTrafficAlertList&);
    friend VISistream& _marshal_out(VISistream&, AIDTrafficAlertList&);

    friend VISostream& _marshal_in(VISostream& _strm, const AIDTrafficAlertList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, AIDTrafficAlertList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_AIDTrafficAlertList;
  extern  ::CORBA::TypeCode_ptr _tc_AIDTrafficAlertList_get();

   void _insert_into_any(::CORBA::Any& _a, const AIDTrafficAlertList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, AIDTrafficAlertList& _val);
  class  AIDTrafficAlertList_out;

  class  AIDTrafficAlertList_var {
    friend class AIDTrafficAlertList_out;
     private:
    AIDTrafficAlertList *_ptr;
     public:
    AIDTrafficAlertList_var() : _ptr((AIDTrafficAlertList*)NULL) {}
    AIDTrafficAlertList_var(AIDTrafficAlertList *_p) : _ptr(_p) {}
    AIDTrafficAlertList_var(const AIDTrafficAlertList_var& _var) :_ptr(AIDTrafficAlertList::_duplicate(_var._ptr)){}
    virtual ~AIDTrafficAlertList_var() { AIDTrafficAlertList::_release(_ptr); }
    AIDTrafficAlertList_var& operator=(AIDTrafficAlertList* _p) {
      AIDTrafficAlertList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    AIDTrafficAlertList_var& operator=(const AIDTrafficAlertList_var& _var) {
      AIDTrafficAlertList::_release(_ptr);
      _ptr = AIDTrafficAlertList::_duplicate(_var._ptr);
      return *this;
    }
    operator AIDTrafficAlertList*() const { return _ptr; }

    AIDTrafficAlertList* operator->() { return _ptr; }
    const AIDTrafficAlertList* operator->() const { return _ptr; }

    operator AIDTrafficAlertList&() { return *_ptr; }
    operator const AIDTrafficAlertList&() const { return *_ptr; }

    const AIDTrafficAlertList& in() const { return *_ptr; }
    AIDTrafficAlertList& inout() { return *_ptr; }
    AIDTrafficAlertList_ptr & out() {
      AIDTrafficAlertList::_release(_ptr);
      _ptr = (AIDTrafficAlertList *)NULL;
      return _ptr;
    }

    AIDTrafficAlertList* _retn() {
      AIDTrafficAlertList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (AIDTrafficAlertList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const AIDTrafficAlertList_var&);
    friend VISistream& _marshal_out(VISistream&, AIDTrafficAlertList_var&);

    structAIDTrafficAlert& operator[](::CORBA::ULong _index);
    const structAIDTrafficAlert& operator[](::CORBA::ULong _index) const;

  };
  class  AIDTrafficAlertList_out {
    private:
      AIDTrafficAlertList_ptr& _ptr;
      static AIDTrafficAlertList* _nil() { return (AIDTrafficAlertList*)NULL; }

      void operator=(const AIDTrafficAlertList_out&);
      void operator=(const AIDTrafficAlertList_var&);
    public:
      AIDTrafficAlertList_out(const AIDTrafficAlertList_out& _o) : _ptr(_o._ptr) {}
      AIDTrafficAlertList_out(AIDTrafficAlertList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      AIDTrafficAlertList_out(AIDTrafficAlertList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      AIDTrafficAlertList_out& operator=(AIDTrafficAlertList* _p) {
        _ptr = _p;
        return *this;
      }
      operator AIDTrafficAlertList_ptr&() { return _ptr; }
      AIDTrafficAlertList_ptr& ptr() { return _ptr; }
      AIDTrafficAlertList* operator->() { return _ptr; }
  };
  // idl struct: itransport::Traffic_Alert_Inference
  struct  Traffic_Alert_Inference {

    ::CORBA::String_var alert_id;
    ::CORBA::String_var userId;
    ::CORBA::LongLong detectDate;
    ::CORBA::Octet zoneId;
    ::CORBA::LongLong ackDate;
    ::CORBA::Long startPoint;
    ::CORBA::Long endPoint;
    ::CORBA::Boolean eway_Flag;
    ::CORBA::Long duration;
    ::CORBA::String_var roadname;
    ::CORBA::Long segment_id;
    ::CORBA::Char qualif;
    ::CORBA::Float start_km_mark;
    ::CORBA::Float end_km_mark;
    ::CORBA::String_var start_point_desc;
    ::CORBA::String_var end_point_desc;
    ::CORBA::Short eway_dir;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_Inference&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_Inference&);

    friend VISostream& _marshal_in(VISostream& _strm, const Traffic_Alert_Inference* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, Traffic_Alert_Inference*& _obj);

  };
  typedef Traffic_Alert_Inference * Traffic_Alert_Inference_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_Inference;
  extern  ::CORBA::TypeCode_ptr _tc_Traffic_Alert_Inference_get();

   void _insert_into_any(::CORBA::Any& _a, const Traffic_Alert_Inference& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, Traffic_Alert_Inference& _val);

  class  Traffic_Alert_Inference_out;

  class  Traffic_Alert_Inference_var {
    friend class Traffic_Alert_Inference_out;
  private:
    Traffic_Alert_Inference_ptr _ptr;
  public:
    Traffic_Alert_Inference_var() : _ptr((Traffic_Alert_Inference*)NULL) {}
    Traffic_Alert_Inference_var(Traffic_Alert_Inference *_p) : _ptr(_p) {}

    Traffic_Alert_Inference_var(const Traffic_Alert_Inference_var& _var) {
      _ptr = _var._ptr ? (new Traffic_Alert_Inference(*_var._ptr)) : (Traffic_Alert_Inference*)NULL;
    }

    virtual ~Traffic_Alert_Inference_var() { delete _ptr; }
    Traffic_Alert_Inference_var& operator=(Traffic_Alert_Inference* _p);
    Traffic_Alert_Inference_var& operator=(const Traffic_Alert_Inference_var& _var);
    operator Traffic_Alert_Inference*() const { return _ptr; }

    Traffic_Alert_Inference* operator->() { return _ptr; }
    const Traffic_Alert_Inference* operator->() const { return _ptr; }

    operator Traffic_Alert_Inference&() { return *_ptr; }
    operator const Traffic_Alert_Inference&() const { return *_ptr; }

    const Traffic_Alert_Inference& in() const { return *_ptr; }
    Traffic_Alert_Inference& inout() { return *_ptr; }
    Traffic_Alert_Inference_ptr& out() {
      delete _ptr;
      _ptr = (Traffic_Alert_Inference_ptr) NULL;
      return _ptr;
    }

    Traffic_Alert_Inference_ptr _retn() {
      Traffic_Alert_Inference_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (Traffic_Alert_Inference_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const Traffic_Alert_Inference_var&);
    friend VISistream& _marshal_out(VISistream&, Traffic_Alert_Inference_var&);
  };
  class  Traffic_Alert_Inference_out {
    private:
      Traffic_Alert_Inference_ptr& _ptr;
      static Traffic_Alert_Inference* _nil() { return (Traffic_Alert_Inference*)NULL; }

      void operator=(const Traffic_Alert_Inference_out&);
      void operator=(const Traffic_Alert_Inference_var&);
    public:
      Traffic_Alert_Inference_out(const Traffic_Alert_Inference_out& _o) : _ptr(_o._ptr) {}
      Traffic_Alert_Inference_out(Traffic_Alert_Inference_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      Traffic_Alert_Inference_out(Traffic_Alert_Inference_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      Traffic_Alert_Inference_out& operator=(Traffic_Alert_Inference* _p) {
        _ptr = _p;
        return *this;
      }
      operator Traffic_Alert_Inference_ptr&() { return _ptr; }
      Traffic_Alert_Inference_ptr& ptr() { return _ptr; }
      Traffic_Alert_Inference* operator->() { return _ptr; }
  };
  // idl struct: itransport::structTravelTime
  struct  structTravelTime {

    ::CORBA::String_var entrance_name;
    ::CORBA::String_var exit_name;
    ::CORBA::Long travel_time;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structTravelTime&);
    friend VISistream& _marshal_out(VISistream&, structTravelTime&);

    friend VISostream& _marshal_in(VISostream& _strm, const structTravelTime* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structTravelTime*& _obj);

  };
  typedef structTravelTime * structTravelTime_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structTravelTime;
  extern  ::CORBA::TypeCode_ptr _tc_structTravelTime_get();

   void _insert_into_any(::CORBA::Any& _a, const structTravelTime& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structTravelTime& _val);

  class  structTravelTime_out;

  class  structTravelTime_var {
    friend class structTravelTime_out;
  private:
    structTravelTime_ptr _ptr;
  public:
    structTravelTime_var() : _ptr((structTravelTime*)NULL) {}
    structTravelTime_var(structTravelTime *_p) : _ptr(_p) {}

    structTravelTime_var(const structTravelTime_var& _var) {
      _ptr = _var._ptr ? (new structTravelTime(*_var._ptr)) : (structTravelTime*)NULL;
    }

    virtual ~structTravelTime_var() { delete _ptr; }
    structTravelTime_var& operator=(structTravelTime* _p);
    structTravelTime_var& operator=(const structTravelTime_var& _var);
    operator structTravelTime*() const { return _ptr; }

    structTravelTime* operator->() { return _ptr; }
    const structTravelTime* operator->() const { return _ptr; }

    operator structTravelTime&() { return *_ptr; }
    operator const structTravelTime&() const { return *_ptr; }

    const structTravelTime& in() const { return *_ptr; }
    structTravelTime& inout() { return *_ptr; }
    structTravelTime_ptr& out() {
      delete _ptr;
      _ptr = (structTravelTime_ptr) NULL;
      return _ptr;
    }

    structTravelTime_ptr _retn() {
      structTravelTime_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structTravelTime_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structTravelTime_var&);
    friend VISistream& _marshal_out(VISistream&, structTravelTime_var&);
  };
  class  structTravelTime_out {
    private:
      structTravelTime_ptr& _ptr;
      static structTravelTime* _nil() { return (structTravelTime*)NULL; }

      void operator=(const structTravelTime_out&);
      void operator=(const structTravelTime_var&);
    public:
      structTravelTime_out(const structTravelTime_out& _o) : _ptr(_o._ptr) {}
      structTravelTime_out(structTravelTime_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structTravelTime_out(structTravelTime_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structTravelTime_out& operator=(structTravelTime* _p) {
        _ptr = _p;
        return *this;
      }
      operator structTravelTime_ptr&() { return _ptr; }
      structTravelTime_ptr& ptr() { return _ptr; }
      structTravelTime* operator->() { return _ptr; }
  };
  class  TravelTimeList;
  typedef TravelTimeList* TravelTimeList_ptr;

  class  TravelTimeList : private VISResource {
  private:
    structTravelTime *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structTravelTime *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structTravelTime* _data);

    TravelTimeList(::CORBA::ULong _max = 0);
    TravelTimeList(::CORBA::ULong max, ::CORBA::ULong length,
                   structTravelTime *_data,
                   ::CORBA::Boolean release = (::CORBA::Boolean)0);
    TravelTimeList(const TravelTimeList&);
    virtual ~TravelTimeList();

    TravelTimeList& operator=(const TravelTimeList&);
    TravelTimeList& operator=(const TravelTimeList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 structTravelTime *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structTravelTime *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structTravelTime* get_buffer() const;

    structTravelTime& operator[](::CORBA::ULong _index);
    const structTravelTime& operator[](::CORBA::ULong _index) const;

    static TravelTimeList *_duplicate(TravelTimeList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(TravelTimeList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const TravelTimeList&);
    friend VISistream& _marshal_out(VISistream&, TravelTimeList&);

    friend VISostream& _marshal_in(VISostream& _strm, const TravelTimeList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, TravelTimeList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_TravelTimeList;
  extern  ::CORBA::TypeCode_ptr _tc_TravelTimeList_get();

   void _insert_into_any(::CORBA::Any& _a, const TravelTimeList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, TravelTimeList& _val);
  class  TravelTimeList_out;

  class  TravelTimeList_var {
    friend class TravelTimeList_out;
     private:
    TravelTimeList *_ptr;
     public:
    TravelTimeList_var() : _ptr((TravelTimeList*)NULL) {}
    TravelTimeList_var(TravelTimeList *_p) : _ptr(_p) {}
    TravelTimeList_var(const TravelTimeList_var& _var) :_ptr(TravelTimeList::_duplicate(_var._ptr)){}
    virtual ~TravelTimeList_var() { TravelTimeList::_release(_ptr); }
    TravelTimeList_var& operator=(TravelTimeList* _p) {
      TravelTimeList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    TravelTimeList_var& operator=(const TravelTimeList_var& _var) {
      TravelTimeList::_release(_ptr);
      _ptr = TravelTimeList::_duplicate(_var._ptr);
      return *this;
    }
    operator TravelTimeList*() const { return _ptr; }

    TravelTimeList* operator->() { return _ptr; }
    const TravelTimeList* operator->() const { return _ptr; }

    operator TravelTimeList&() { return *_ptr; }
    operator const TravelTimeList&() const { return *_ptr; }

    const TravelTimeList& in() const { return *_ptr; }
    TravelTimeList& inout() { return *_ptr; }
    TravelTimeList_ptr & out() {
      TravelTimeList::_release(_ptr);
      _ptr = (TravelTimeList *)NULL;
      return _ptr;
    }

    TravelTimeList* _retn() {
      TravelTimeList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (TravelTimeList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const TravelTimeList_var&);
    friend VISistream& _marshal_out(VISistream&, TravelTimeList_var&);

    structTravelTime& operator[](::CORBA::ULong _index);
    const structTravelTime& operator[](::CORBA::ULong _index) const;

  };
  class  TravelTimeList_out {
    private:
      TravelTimeList_ptr& _ptr;
      static TravelTimeList* _nil() { return (TravelTimeList*)NULL; }

      void operator=(const TravelTimeList_out&);
      void operator=(const TravelTimeList_var&);
    public:
      TravelTimeList_out(const TravelTimeList_out& _o) : _ptr(_o._ptr) {}
      TravelTimeList_out(TravelTimeList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      TravelTimeList_out(TravelTimeList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      TravelTimeList_out& operator=(TravelTimeList* _p) {
        _ptr = _p;
        return *this;
      }
      operator TravelTimeList_ptr&() { return _ptr; }
      TravelTimeList_ptr& ptr() { return _ptr; }
      TravelTimeList* operator->() { return _ptr; }
  };
  // idl struct: itransport::structSystemInfo
  struct  structSystemInfo {

    ::CORBA::String_var hostName;
    ::CORBA::String_var ipAddress;
    ::CORBA::Float cpuUsage;
    ::CORBA::Float totalSpace;
    ::CORBA::Float spaceUsed;
    ::CORBA::String_var networkStatus;
    ::CORBA::String_var appStatus;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structSystemInfo&);
    friend VISistream& _marshal_out(VISistream&, structSystemInfo&);

    friend VISostream& _marshal_in(VISostream& _strm, const structSystemInfo* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structSystemInfo*& _obj);

  };
  typedef structSystemInfo * structSystemInfo_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structSystemInfo;
  extern  ::CORBA::TypeCode_ptr _tc_structSystemInfo_get();

   void _insert_into_any(::CORBA::Any& _a, const structSystemInfo& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structSystemInfo& _val);

  class  structSystemInfo_out;

  class  structSystemInfo_var {
    friend class structSystemInfo_out;
  private:
    structSystemInfo_ptr _ptr;
  public:
    structSystemInfo_var() : _ptr((structSystemInfo*)NULL) {}
    structSystemInfo_var(structSystemInfo *_p) : _ptr(_p) {}

    structSystemInfo_var(const structSystemInfo_var& _var) {
      _ptr = _var._ptr ? (new structSystemInfo(*_var._ptr)) : (structSystemInfo*)NULL;
    }

    virtual ~structSystemInfo_var() { delete _ptr; }
    structSystemInfo_var& operator=(structSystemInfo* _p);
    structSystemInfo_var& operator=(const structSystemInfo_var& _var);
    operator structSystemInfo*() const { return _ptr; }

    structSystemInfo* operator->() { return _ptr; }
    const structSystemInfo* operator->() const { return _ptr; }

    operator structSystemInfo&() { return *_ptr; }
    operator const structSystemInfo&() const { return *_ptr; }

    const structSystemInfo& in() const { return *_ptr; }
    structSystemInfo& inout() { return *_ptr; }
    structSystemInfo_ptr& out() {
      delete _ptr;
      _ptr = (structSystemInfo_ptr) NULL;
      return _ptr;
    }

    structSystemInfo_ptr _retn() {
      structSystemInfo_ptr temp_ptr;
      temp_ptr = _ptr;
      _ptr = (structSystemInfo_ptr) NULL;
      return temp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const structSystemInfo_var&);
    friend VISistream& _marshal_out(VISistream&, structSystemInfo_var&);
  };
  class  structSystemInfo_out {
    private:
      structSystemInfo_ptr& _ptr;
      static structSystemInfo* _nil() { return (structSystemInfo*)NULL; }

      void operator=(const structSystemInfo_out&);
      void operator=(const structSystemInfo_var&);
    public:
      structSystemInfo_out(const structSystemInfo_out& _o) : _ptr(_o._ptr) {}
      structSystemInfo_out(structSystemInfo_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      structSystemInfo_out(structSystemInfo_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      structSystemInfo_out& operator=(structSystemInfo* _p) {
        _ptr = _p;
        return *this;
      }
      operator structSystemInfo_ptr&() { return _ptr; }
      structSystemInfo_ptr& ptr() { return _ptr; }
      structSystemInfo* operator->() { return _ptr; }
  };
  // idl struct: itransport::structKPEFusedData
  struct  structKPEFusedData {

    ::CORBA::LongLong data_time;
    ::CORBA::Long link_id;
    ::CORBA::Long speed;
    ::CORBA::Long vol;
    ::CORBA::Long occ;
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG
    friend VISostream& _marshal_in(VISostream&, const structKPEFusedData&);
    friend VISistream& _marshal_out(VISistream&, structKPEFusedData&);

    friend VISostream& _marshal_in(VISostream& _strm, const structKPEFusedData* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, structKPEFusedData*& _obj);

  };
  typedef structKPEFusedData * structKPEFusedData_ptr;

  extern  ::CORBA::TypeCode_ptr _tc_structKPEFusedData;
  extern  ::CORBA::TypeCode_ptr _tc_structKPEFusedData_get();

   void _insert_into_any(::CORBA::Any& _a, const structKPEFusedData& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, structKPEFusedData& _val);

  class  structKPEFusedData_var {
  private:
    structKPEFusedData_ptr _ptr;
  public:
    structKPEFusedData_var() : _ptr((structKPEFusedData*)NULL) {}
    structKPEFusedData_var(structKPEFusedData *_p) : _ptr(_p) {}

    structKPEFusedData_var(const structKPEFusedData_var& _var) {
      _ptr = _var._ptr ? (new structKPEFusedData(*_var._ptr)) : (structKPEFusedData*)NULL;
    }

    virtual ~structKPEFusedData_var() { delete _ptr; }
    structKPEFusedData_var& operator=(structKPEFusedData* _p);
    structKPEFusedData_var& operator=(const structKPEFusedData_var& _var);
    operator structKPEFusedData*() const { return _ptr; }

    structKPEFusedData* operator->() { return _ptr; }
    const structKPEFusedData* operator->() const { return _ptr; }

    operator structKPEFusedData&() { return *_ptr; }
    operator const structKPEFusedData&() const { return *_ptr; }

    const structKPEFusedData& in() const { return *_ptr; }
    structKPEFusedData& inout() { return *_ptr; }
    structKPEFusedData& out() { return *_ptr; }
    structKPEFusedData _retn() { return *_ptr; }
    friend VISostream& _marshal_in(VISostream&, const structKPEFusedData_var&);
    friend VISistream& _marshal_out(VISistream&, structKPEFusedData_var&);
  };
  typedef structKPEFusedData& structKPEFusedData_out;
  class  KPEFusedDataList;
  typedef KPEFusedDataList* KPEFusedDataList_ptr;

  class  KPEFusedDataList : private VISResource {
  private:
    structKPEFusedData *_contents;
    ::CORBA::ULong _count;
    ::CORBA::ULong _num_allocated;
    ::CORBA::Boolean _release_flag;

  public:
    #if defined(MSVCNEWDLL_BUG)
      void *operator new(size_t ts);
      void *operator new(size_t ts, char*, int) {return operator new(ts);}
      void operator delete(void *p);
    #endif // MSVCNEWDLL_BUG

    static structKPEFusedData *allocbuf(::CORBA::ULong _nelems);
    static void freebuf(structKPEFusedData* _data);

    KPEFusedDataList(::CORBA::ULong _max = 0);
    KPEFusedDataList(::CORBA::ULong max, ::CORBA::ULong length,
                     structKPEFusedData *_data,
                     ::CORBA::Boolean release = (::CORBA::Boolean)0);
    KPEFusedDataList(const KPEFusedDataList&);
    virtual ~KPEFusedDataList();

    KPEFusedDataList& operator=(const KPEFusedDataList&);
    KPEFusedDataList& operator=(const KPEFusedDataList* _obj) {
      assert(_obj);
      return operator=(*_obj);
    }

    ::CORBA::ULong maximum() const { return _num_allocated; }

    void length(::CORBA::ULong _len);
    ::CORBA::ULong length() const { return _count; }

    void replace(::CORBA::ULong _max, ::CORBA::ULong _len,
                 structKPEFusedData *_data,
                 ::CORBA::Boolean _release = (::CORBA::Boolean)0);

    ::CORBA::Boolean _vis_release_flag () const { return _release_flag; }

    structKPEFusedData *get_buffer(::CORBA::Boolean orphan = (::CORBA::Boolean) 0);
    const structKPEFusedData* get_buffer() const;

    structKPEFusedData& operator[](::CORBA::ULong _index);
    const structKPEFusedData& operator[](::CORBA::ULong _index) const;

    static KPEFusedDataList *_duplicate(KPEFusedDataList* _ptr) {
      if (_ptr) _ptr->_ref();
      return _ptr;
    }

    static void _release(KPEFusedDataList *_ptr) {
      if (_ptr && (_ptr->_deref() == 0L)) 
        delete _ptr;
    }

    friend VISostream& _marshal_in(VISostream&, const KPEFusedDataList&);
    friend VISistream& _marshal_out(VISistream&, KPEFusedDataList&);

    friend VISostream& _marshal_in(VISostream& _strm, const KPEFusedDataList* _obj);
    friend VISistream& _marshal_out(VISistream& _strm, KPEFusedDataList_ptr& _obj);

  };

  extern  ::CORBA::TypeCode_ptr _tc_KPEFusedDataList;
  extern  ::CORBA::TypeCode_ptr _tc_KPEFusedDataList_get();

   void _insert_into_any(::CORBA::Any& _a, const KPEFusedDataList& _val);
   ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& _a, KPEFusedDataList& _val);
  class  KPEFusedDataList_out;

  class  KPEFusedDataList_var {
    friend class KPEFusedDataList_out;
     private:
    KPEFusedDataList *_ptr;
     public:
    KPEFusedDataList_var() : _ptr((KPEFusedDataList*)NULL) {}
    KPEFusedDataList_var(KPEFusedDataList *_p) : _ptr(_p) {}
    KPEFusedDataList_var(const KPEFusedDataList_var& _var) :_ptr(KPEFusedDataList::_duplicate(_var._ptr)){}
    virtual ~KPEFusedDataList_var() { KPEFusedDataList::_release(_ptr); }
    KPEFusedDataList_var& operator=(KPEFusedDataList* _p) {
      KPEFusedDataList::_release(_ptr);
      _ptr = _p;
      return *this;
    }

    KPEFusedDataList_var& operator=(const KPEFusedDataList_var& _var) {
      KPEFusedDataList::_release(_ptr);
      _ptr = KPEFusedDataList::_duplicate(_var._ptr);
      return *this;
    }
    operator KPEFusedDataList*() const { return _ptr; }

    KPEFusedDataList* operator->() { return _ptr; }
    const KPEFusedDataList* operator->() const { return _ptr; }

    operator KPEFusedDataList&() { return *_ptr; }
    operator const KPEFusedDataList&() const { return *_ptr; }

    const KPEFusedDataList& in() const { return *_ptr; }
    KPEFusedDataList& inout() { return *_ptr; }
    KPEFusedDataList_ptr & out() {
      KPEFusedDataList::_release(_ptr);
      _ptr = (KPEFusedDataList *)NULL;
      return _ptr;
    }

    KPEFusedDataList* _retn() {
      KPEFusedDataList* _tmp_ptr;
      _tmp_ptr = _ptr;
      _ptr = (KPEFusedDataList *)NULL;
      return _tmp_ptr;
    }
    friend VISostream& _marshal_in(VISostream&, const KPEFusedDataList_var&);
    friend VISistream& _marshal_out(VISistream&, KPEFusedDataList_var&);

    structKPEFusedData& operator[](::CORBA::ULong _index);
    const structKPEFusedData& operator[](::CORBA::ULong _index) const;

  };
  class  KPEFusedDataList_out {
    private:
      KPEFusedDataList_ptr& _ptr;
      static KPEFusedDataList* _nil() { return (KPEFusedDataList*)NULL; }

      void operator=(const KPEFusedDataList_out&);
      void operator=(const KPEFusedDataList_var&);
    public:
      KPEFusedDataList_out(const KPEFusedDataList_out& _o) : _ptr(_o._ptr) {}
      KPEFusedDataList_out(KPEFusedDataList_ptr& _p) : _ptr(_p) {
        _ptr = _nil();
      }
      KPEFusedDataList_out(KPEFusedDataList_var& _v) : _ptr(_v._ptr) {
        _v = _nil();
      }
      KPEFusedDataList_out& operator=(KPEFusedDataList* _p) {
        _ptr = _p;
        return *this;
      }
      operator KPEFusedDataList_ptr&() { return _ptr; }
      KPEFusedDataList_ptr& ptr() { return _ptr; }
      KPEFusedDataList* operator->() { return _ptr; }
  };

  // declare marshal operations
  VISostream& _marshal_in(VISostream& s, const OctetList& v);
  VISistream& _marshal_out(VISistream& s, OctetList& v);
  VISostream& _marshal_in(VISostream& s, const OctetList* v);
  VISistream& _marshal_out(VISistream& s, OctetList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const OctetList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, OctetList& v);
  VISostream& _marshal_in(VISostream& s, const OctetList_var& v);
  VISistream& _marshal_out(VISistream& s, OctetList_var& v);
  VISostream& _marshal_in(VISostream& s, const IntList& v);
  VISistream& _marshal_out(VISistream& s, IntList& v);
  VISostream& _marshal_in(VISostream& s, const IntList* v);
  VISistream& _marshal_out(VISistream& s, IntList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const IntList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IntList& v);
  VISostream& _marshal_in(VISostream& s, const IntList_var& v);
  VISistream& _marshal_out(VISistream& s, IntList_var& v);
  VISostream& _marshal_in(VISostream& s, const LongList& v);
  VISistream& _marshal_out(VISistream& s, LongList& v);
  VISostream& _marshal_in(VISostream& s, const LongList* v);
  VISistream& _marshal_out(VISistream& s, LongList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const LongList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, LongList& v);
  VISostream& _marshal_in(VISostream& s, const LongList_var& v);
  VISistream& _marshal_out(VISistream& s, LongList_var& v);
  VISostream& _marshal_in(VISostream& s, const FloatList& v);
  VISistream& _marshal_out(VISistream& s, FloatList& v);
  VISostream& _marshal_in(VISostream& s, const FloatList* v);
  VISistream& _marshal_out(VISistream& s, FloatList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const FloatList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, FloatList& v);
  VISostream& _marshal_in(VISostream& s, const FloatList_var& v);
  VISistream& _marshal_out(VISistream& s, FloatList_var& v);
  VISostream& _marshal_in(VISostream& s, const BooleanList& v);
  VISistream& _marshal_out(VISistream& s, BooleanList& v);
  VISostream& _marshal_in(VISostream& s, const BooleanList* v);
  VISistream& _marshal_out(VISistream& s, BooleanList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const BooleanList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, BooleanList& v);
  VISostream& _marshal_in(VISostream& s, const BooleanList_var& v);
  VISistream& _marshal_out(VISistream& s, BooleanList_var& v);
  VISostream& _marshal_in(VISostream& s, const CharList& v);
  VISistream& _marshal_out(VISistream& s, CharList& v);
  VISostream& _marshal_in(VISostream& s, const CharList* v);
  VISistream& _marshal_out(VISistream& s, CharList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const CharList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, CharList& v);
  VISostream& _marshal_in(VISostream& s, const CharList_var& v);
  VISistream& _marshal_out(VISistream& s, CharList_var& v);
  VISostream& _marshal_in(VISostream& s, const StringList& v);
  VISistream& _marshal_out(VISistream& s, StringList& v);
  VISostream& _marshal_in(VISostream& s, const StringList* v);
  VISistream& _marshal_out(VISistream& s, StringList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const StringList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, StringList& v);
  VISostream& _marshal_in(VISostream& s, const StringList_var& v);
  VISistream& _marshal_out(VISistream& s, StringList_var& v);
  VISostream& _marshal_in(VISostream& s, const FgVmsBitmap& v);
  VISistream& _marshal_out(VISistream& s, FgVmsBitmap& v);
  VISostream& _marshal_in(VISostream& s, const FgVmsBitmap* v);
  VISistream& _marshal_out(VISistream& s, FgVmsBitmap*& v);
  void _insert_into_any(::CORBA::Any& a, const FgVmsBitmap& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, FgVmsBitmap& v);
  VISostream& _marshal_in(VISostream& s, const FgVmsBitmap_var& v);
  VISistream& _marshal_out(VISistream& s, FgVmsBitmap_var& v);
  VISostream& _marshal_in(VISostream& s, const FgVmsBitmapSeq& v);
  VISistream& _marshal_out(VISistream& s, FgVmsBitmapSeq& v);
  VISostream& _marshal_in(VISostream& s, const FgVmsBitmapSeq* v);
  VISistream& _marshal_out(VISistream& s, FgVmsBitmapSeq_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const FgVmsBitmapSeq& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, FgVmsBitmapSeq& v);
  VISostream& _marshal_in(VISostream& s, const FgVmsBitmapSeq_var& v);
  VISistream& _marshal_out(VISistream& s, FgVmsBitmapSeq_var& v);
  VISostream& _marshal_in(VISostream& s, const structincident& v);
  VISistream& _marshal_out(VISistream& s, structincident& v);
  VISostream& _marshal_in(VISostream& s, const structincident* v);
  VISistream& _marshal_out(VISistream& s, structincident*& v);
  void _insert_into_any(::CORBA::Any& a, const structincident& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structincident& v);
  VISostream& _marshal_in(VISostream& s, const structincident_var& v);
  VISistream& _marshal_out(VISistream& s, structincident_var& v);
  VISostream& _marshal_in(VISostream& s, const IncidentList& v);
  VISistream& _marshal_out(VISistream& s, IncidentList& v);
  VISostream& _marshal_in(VISostream& s, const IncidentList* v);
  VISistream& _marshal_out(VISistream& s, IncidentList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const IncidentList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IncidentList& v);
  VISostream& _marshal_in(VISostream& s, const IncidentList_var& v);
  VISistream& _marshal_out(VISistream& s, IncidentList_var& v);
  VISostream& _marshal_in(VISostream& s, const structalert& v);
  VISistream& _marshal_out(VISistream& s, structalert& v);
  VISostream& _marshal_in(VISostream& s, const structalert* v);
  VISistream& _marshal_out(VISistream& s, structalert*& v);
  void _insert_into_any(::CORBA::Any& a, const structalert& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structalert& v);
  VISostream& _marshal_in(VISostream& s, const structalert_var& v);
  VISistream& _marshal_out(VISistream& s, structalert_var& v);
  VISostream& _marshal_in(VISostream& s, const AlertList& v);
  VISistream& _marshal_out(VISistream& s, AlertList& v);
  VISostream& _marshal_in(VISostream& s, const AlertList* v);
  VISistream& _marshal_out(VISistream& s, AlertList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const AlertList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, AlertList& v);
  VISostream& _marshal_in(VISostream& s, const AlertList_var& v);
  VISistream& _marshal_out(VISistream& s, AlertList_var& v);
  VISostream& _marshal_in(VISostream& s, const structPartialIR& v);
  VISistream& _marshal_out(VISistream& s, structPartialIR& v);
  VISostream& _marshal_in(VISostream& s, const structPartialIR* v);
  VISistream& _marshal_out(VISistream& s, structPartialIR*& v);
  void _insert_into_any(::CORBA::Any& a, const structPartialIR& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structPartialIR& v);
  VISostream& _marshal_in(VISostream& s, const structPartialIR_var& v);
  VISistream& _marshal_out(VISistream& s, structPartialIR_var& v);
  VISostream& _marshal_in(VISostream& s, const PartialIRList& v);
  VISistream& _marshal_out(VISistream& s, PartialIRList& v);
  VISostream& _marshal_in(VISostream& s, const PartialIRList* v);
  VISistream& _marshal_out(VISistream& s, PartialIRList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const PartialIRList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, PartialIRList& v);
  VISostream& _marshal_in(VISostream& s, const PartialIRList_var& v);
  VISistream& _marshal_out(VISistream& s, PartialIRList_var& v);
  VISostream& _marshal_in(VISostream& s, const structTEMIR& v);
  VISistream& _marshal_out(VISistream& s, structTEMIR& v);
  VISostream& _marshal_in(VISostream& s, const structTEMIR* v);
  VISistream& _marshal_out(VISistream& s, structTEMIR*& v);
  void _insert_into_any(::CORBA::Any& a, const structTEMIR& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structTEMIR& v);
  VISostream& _marshal_in(VISostream& s, const structTEMIR_var& v);
  VISistream& _marshal_out(VISistream& s, structTEMIR_var& v);
  VISostream& _marshal_in(VISostream& s, const TEMIRList& v);
  VISistream& _marshal_out(VISistream& s, TEMIRList& v);
  VISostream& _marshal_in(VISostream& s, const TEMIRList* v);
  VISistream& _marshal_out(VISistream& s, TEMIRList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const TEMIRList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, TEMIRList& v);
  VISostream& _marshal_in(VISostream& s, const TEMIRList_var& v);
  VISistream& _marshal_out(VISistream& s, TEMIRList_var& v);
  VISostream& _marshal_in(VISostream& s, const structSIMIR& v);
  VISistream& _marshal_out(VISistream& s, structSIMIR& v);
  VISostream& _marshal_in(VISostream& s, const structSIMIR* v);
  VISistream& _marshal_out(VISistream& s, structSIMIR*& v);
  void _insert_into_any(::CORBA::Any& a, const structSIMIR& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structSIMIR& v);
  VISostream& _marshal_in(VISostream& s, const structSIMIR_var& v);
  VISistream& _marshal_out(VISistream& s, structSIMIR_var& v);
  VISostream& _marshal_in(VISostream& s, const structDisseIncident& v);
  VISistream& _marshal_out(VISistream& s, structDisseIncident& v);
  VISostream& _marshal_in(VISostream& s, const structDisseIncident* v);
  VISistream& _marshal_out(VISistream& s, structDisseIncident*& v);
  void _insert_into_any(::CORBA::Any& a, const structDisseIncident& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structDisseIncident& v);
  VISostream& _marshal_in(VISostream& s, const structDisseIncident_var& v);
  VISistream& _marshal_out(VISistream& s, structDisseIncident_var& v);
  VISostream& _marshal_in(VISostream& s, const DisseIncidentList& v);
  VISistream& _marshal_out(VISistream& s, DisseIncidentList& v);
  VISostream& _marshal_in(VISostream& s, const DisseIncidentList* v);
  VISistream& _marshal_out(VISistream& s, DisseIncidentList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const DisseIncidentList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, DisseIncidentList& v);
  VISostream& _marshal_in(VISostream& s, const DisseIncidentList_var& v);
  VISistream& _marshal_out(VISistream& s, DisseIncidentList_var& v);
  VISostream& _marshal_in(VISostream& s, const structGlideAlarm& v);
  VISistream& _marshal_out(VISistream& s, structGlideAlarm& v);
  VISostream& _marshal_in(VISostream& s, const structGlideAlarm* v);
  VISistream& _marshal_out(VISistream& s, structGlideAlarm*& v);
  void _insert_into_any(::CORBA::Any& a, const structGlideAlarm& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structGlideAlarm& v);
  VISostream& _marshal_in(VISostream& s, const structGlideAlarm_var& v);
  VISistream& _marshal_out(VISistream& s, structGlideAlarm_var& v);
  VISostream& _marshal_in(VISostream& s, const GlideAlarmList& v);
  VISistream& _marshal_out(VISistream& s, GlideAlarmList& v);
  VISostream& _marshal_in(VISostream& s, const GlideAlarmList* v);
  VISistream& _marshal_out(VISistream& s, GlideAlarmList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const GlideAlarmList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, GlideAlarmList& v);
  VISostream& _marshal_in(VISostream& s, const GlideAlarmList_var& v);
  VISistream& _marshal_out(VISistream& s, GlideAlarmList_var& v);
  VISostream& _marshal_in(VISostream& s, const structGlideAlarmDissem& v);
  VISistream& _marshal_out(VISistream& s, structGlideAlarmDissem& v);
  VISostream& _marshal_in(VISostream& s, const structGlideAlarmDissem* v);
  VISistream& _marshal_out(VISistream& s, structGlideAlarmDissem*& v);
  void _insert_into_any(::CORBA::Any& a, const structGlideAlarmDissem& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structGlideAlarmDissem& v);
  VISostream& _marshal_in(VISostream& s, const structGlideAlarmDissem_var& v);
  VISistream& _marshal_out(VISistream& s, structGlideAlarmDissem_var& v);
  VISostream& _marshal_in(VISostream& s, const GlideAlarmDissemList& v);
  VISistream& _marshal_out(VISistream& s, GlideAlarmDissemList& v);
  VISostream& _marshal_in(VISostream& s, const GlideAlarmDissemList* v);
  VISistream& _marshal_out(VISistream& s, GlideAlarmDissemList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const GlideAlarmDissemList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, GlideAlarmDissemList& v);
  VISostream& _marshal_in(VISostream& s, const GlideAlarmDissemList_var& v);
  VISistream& _marshal_out(VISistream& s, GlideAlarmDissemList_var& v);
  VISostream& _marshal_in(VISostream& s, const structPoint& v);
  VISistream& _marshal_out(VISistream& s, structPoint& v);
  VISostream& _marshal_in(VISostream& s, const structPoint* v);
  VISistream& _marshal_out(VISistream& s, structPoint*& v);
  void _insert_into_any(::CORBA::Any& a, const structPoint& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structPoint& v);
  VISostream& _marshal_in(VISostream& s, const structPoint_var& v);
  VISistream& _marshal_out(VISistream& s, structPoint_var& v);
  VISostream& _marshal_in(VISostream& s, const PointList& v);
  VISistream& _marshal_out(VISistream& s, PointList& v);
  VISostream& _marshal_in(VISostream& s, const PointList* v);
  VISistream& _marshal_out(VISistream& s, PointList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const PointList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, PointList& v);
  VISostream& _marshal_in(VISostream& s, const PointList_var& v);
  VISistream& _marshal_out(VISistream& s, PointList_var& v);
  VISostream& _marshal_in(VISostream& s, const structIPCmd& v);
  VISistream& _marshal_out(VISistream& s, structIPCmd& v);
  VISostream& _marshal_in(VISostream& s, const structIPCmd* v);
  VISistream& _marshal_out(VISistream& s, structIPCmd*& v);
  void _insert_into_any(::CORBA::Any& a, const structIPCmd& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structIPCmd& v);
  VISostream& _marshal_in(VISostream& s, const structIPCmd_var& v);
  VISistream& _marshal_out(VISistream& s, structIPCmd_var& v);
  VISostream& _marshal_in(VISostream& s, const IPCmdList& v);
  VISistream& _marshal_out(VISistream& s, IPCmdList& v);
  VISostream& _marshal_in(VISostream& s, const IPCmdList* v);
  VISistream& _marshal_out(VISistream& s, IPCmdList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const IPCmdList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, IPCmdList& v);
  VISostream& _marshal_in(VISostream& s, const IPCmdList_var& v);
  VISistream& _marshal_out(VISistream& s, IPCmdList_var& v);
  VISostream& _marshal_in(VISostream& s, const structAIDTrafficAlert& v);
  VISistream& _marshal_out(VISistream& s, structAIDTrafficAlert& v);
  VISostream& _marshal_in(VISostream& s, const structAIDTrafficAlert* v);
  VISistream& _marshal_out(VISistream& s, structAIDTrafficAlert*& v);
  void _insert_into_any(::CORBA::Any& a, const structAIDTrafficAlert& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structAIDTrafficAlert& v);
  VISostream& _marshal_in(VISostream& s, const structAIDTrafficAlert_var& v);
  VISistream& _marshal_out(VISistream& s, structAIDTrafficAlert_var& v);
  VISostream& _marshal_in(VISostream& s, const AIDTrafficAlertList& v);
  VISistream& _marshal_out(VISistream& s, AIDTrafficAlertList& v);
  VISostream& _marshal_in(VISostream& s, const AIDTrafficAlertList* v);
  VISistream& _marshal_out(VISistream& s, AIDTrafficAlertList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const AIDTrafficAlertList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, AIDTrafficAlertList& v);
  VISostream& _marshal_in(VISostream& s, const AIDTrafficAlertList_var& v);
  VISistream& _marshal_out(VISistream& s, AIDTrafficAlertList_var& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_Inference& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_Inference& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_Inference* v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_Inference*& v);
  void _insert_into_any(::CORBA::Any& a, const Traffic_Alert_Inference& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, Traffic_Alert_Inference& v);
  VISostream& _marshal_in(VISostream& s, const Traffic_Alert_Inference_var& v);
  VISistream& _marshal_out(VISistream& s, Traffic_Alert_Inference_var& v);
  VISostream& _marshal_in(VISostream& s, const structTravelTime& v);
  VISistream& _marshal_out(VISistream& s, structTravelTime& v);
  VISostream& _marshal_in(VISostream& s, const structTravelTime* v);
  VISistream& _marshal_out(VISistream& s, structTravelTime*& v);
  void _insert_into_any(::CORBA::Any& a, const structTravelTime& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structTravelTime& v);
  VISostream& _marshal_in(VISostream& s, const structTravelTime_var& v);
  VISistream& _marshal_out(VISistream& s, structTravelTime_var& v);
  VISostream& _marshal_in(VISostream& s, const TravelTimeList& v);
  VISistream& _marshal_out(VISistream& s, TravelTimeList& v);
  VISostream& _marshal_in(VISostream& s, const TravelTimeList* v);
  VISistream& _marshal_out(VISistream& s, TravelTimeList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const TravelTimeList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, TravelTimeList& v);
  VISostream& _marshal_in(VISostream& s, const TravelTimeList_var& v);
  VISistream& _marshal_out(VISistream& s, TravelTimeList_var& v);
  VISostream& _marshal_in(VISostream& s, const structSystemInfo& v);
  VISistream& _marshal_out(VISistream& s, structSystemInfo& v);
  VISostream& _marshal_in(VISostream& s, const structSystemInfo* v);
  VISistream& _marshal_out(VISistream& s, structSystemInfo*& v);
  void _insert_into_any(::CORBA::Any& a, const structSystemInfo& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structSystemInfo& v);
  VISostream& _marshal_in(VISostream& s, const structSystemInfo_var& v);
  VISistream& _marshal_out(VISistream& s, structSystemInfo_var& v);
  VISostream& _marshal_in(VISostream& s, const structKPEFusedData& v);
  VISistream& _marshal_out(VISistream& s, structKPEFusedData& v);
  VISostream& _marshal_in(VISostream& s, const structKPEFusedData* v);
  VISistream& _marshal_out(VISistream& s, structKPEFusedData*& v);
  void _insert_into_any(::CORBA::Any& a, const structKPEFusedData& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, structKPEFusedData& v);
  VISostream& _marshal_in(VISostream& s, const structKPEFusedData_var& v);
  VISistream& _marshal_out(VISistream& s, structKPEFusedData_var& v);
  VISostream& _marshal_in(VISostream& s, const KPEFusedDataList& v);
  VISistream& _marshal_out(VISistream& s, KPEFusedDataList& v);
  VISostream& _marshal_in(VISostream& s, const KPEFusedDataList* v);
  VISistream& _marshal_out(VISistream& s, KPEFusedDataList_ptr& v);
  void _insert_into_any(::CORBA::Any& a, const KPEFusedDataList& v);
  ::CORBA::Boolean _extract_from_any(const ::CORBA::Any& a, KPEFusedDataList& v);
  VISostream& _marshal_in(VISostream& s, const KPEFusedDataList_var& v);
  VISistream& _marshal_out(VISistream& s, KPEFusedDataList_var& v);
  // end of marshal operations decl.
}

inline void operator<<=(::CORBA::Any& a, const itransport::structincident& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_Inference& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::FgVmsBitmapSeq& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::PartialIRList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::FgVmsBitmapSeq_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::CharList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::GlideAlarmList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structPoint* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PointList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_Inference*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::TEMIRList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEFusedDataList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structDisseIncident* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structAIDTrafficAlert*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structPartialIR& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structSystemInfo_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::AlertList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structSystemInfo& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::PartialIRList& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IntList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structGlideAlarmDissem* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::DisseIncidentList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::FgVmsBitmap& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structIPCmd*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::BooleanList& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::LongList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structIPCmd& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::StringList* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::FgVmsBitmapSeq& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PartialIRList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::DisseIncidentList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::BooleanList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structKPEFusedData& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::GlideAlarmDissemList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::FloatList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structTEMIR& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structIPCmd& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::OctetList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::AIDTrafficAlertList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structSystemInfo& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structAIDTrafficAlert_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structSIMIR_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::BooleanList& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::KPEFusedDataList& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::OctetList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structalert_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::DisseIncidentList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TEMIRList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structAIDTrafficAlert& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structTEMIR& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PointList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IPCmdList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GlideAlarmList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PointList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structDisseIncident& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::PointList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structDisseIncident& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LongList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structGlideAlarmDissem*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IPCmdList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::AlertList& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::FgVmsBitmapSeq& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structTravelTime& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::CharList& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::KPEFusedDataList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TravelTimeList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::AlertList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structSIMIR& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::FgVmsBitmapSeq& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structalert*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structGlideAlarmDissem_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::FgVmsBitmap_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structGlideAlarm_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structSIMIR& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structPartialIR& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structTravelTime_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::BooleanList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::FloatList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structKPEFusedData_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structIPCmd& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structPartialIR& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structPartialIR* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structincident* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structTravelTime& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structPoint_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structPartialIR_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structDisseIncident_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structIPCmd_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::FgVmsBitmap& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TEMIRList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structSystemInfo& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structPoint*& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::TravelTimeList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GlideAlarmDissemList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PointList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structPoint& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structIPCmd& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::CharList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structGlideAlarm& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structKPEFusedData_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structGlideAlarmDissem_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::BooleanList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IntList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structTravelTime& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::Traffic_Alert_Inference& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::FloatList& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::StringList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structTEMIR* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PartialIRList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GlideAlarmDissemList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LongList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IncidentList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEFusedDataList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structKPEFusedData*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::FloatList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::FloatList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structKPEFusedData& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TEMIRList& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structSIMIR& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::FgVmsBitmapSeq_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::OctetList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TEMIRList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structalert& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::TravelTimeList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_Inference* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IntList& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::AIDTrafficAlertList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::OctetList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::TEMIRList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IncidentList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TEMIRList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structalert& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structGlideAlarmDissem& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structSIMIR& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structSystemInfo_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PointList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TravelTimeList& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::StringList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IPCmdList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::DisseIncidentList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::Traffic_Alert_Inference& v) {
  return itransport::_extract_from_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IntList& v) {
  itransport::_insert_into_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::LongList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TravelTimeList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IPCmdList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::AlertList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structKPEFusedData& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GlideAlarmList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GlideAlarmList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::CharList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structGlideAlarm& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::FgVmsBitmap* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::AIDTrafficAlertList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structIPCmd* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structSIMIR*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::AIDTrafficAlertList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEFusedDataList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::StringList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structTravelTime& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structTEMIR_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GlideAlarmDissemList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::OctetList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structincident_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structAIDTrafficAlert& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::FgVmsBitmapSeq_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structSystemInfo* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structSIMIR_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_Inference& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::OctetList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PartialIRList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structPoint& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structalert& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structincident& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::CharList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEFusedDataList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PointList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structDisseIncident& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IPCmdList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::AlertList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IncidentList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::AlertList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TravelTimeList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IPCmdList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::BooleanList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structGlideAlarmDissem& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structalert& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::FloatList& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structTEMIR& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structGlideAlarmDissem& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GlideAlarmList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::StringList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structSIMIR* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::PartialIRList& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::DisseIncidentList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structTravelTime_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::DisseIncidentList& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structSystemInfo& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::FgVmsBitmapSeq* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IntList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LongList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::Traffic_Alert_Inference_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::Traffic_Alert_Inference_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structGlideAlarm*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::StringList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structAIDTrafficAlert& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structAIDTrafficAlert_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structGlideAlarmDissem& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structDisseIncident_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::StringList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structalert_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::OctetList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structPoint_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structIPCmd_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::OctetList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GlideAlarmDissemList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GlideAlarmList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IntList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::IncidentList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structGlideAlarm* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::LongList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::AlertList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structPoint& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IPCmdList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PartialIRList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IncidentList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::KPEFusedDataList& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::PointList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structTravelTime* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IPCmdList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::FloatList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::KPEFusedDataList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::FgVmsBitmap& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structincident& v) {
  return itransport::_extract_from_any(a, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::AIDTrafficAlertList& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::AIDTrafficAlertList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::FgVmsBitmap_var& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structDisseIncident& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::AlertList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structPoint& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LongList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::BooleanList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structGlideAlarm_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structPartialIR& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structincident& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structSystemInfo*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TEMIRList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structalert* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::CharList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::DisseIncidentList& v) {
  itransport::_insert_into_any(a, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::IncidentList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::CharList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IntList* v) {
  return itransport::_marshal_in(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structAIDTrafficAlert& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::FgVmsBitmap*& v) {
  return itransport::_marshal_out(s, v);
}
inline ::CORBA::Boolean operator>>=(const ::CORBA::Any& a, itransport::structGlideAlarm& v) {
  return itransport::_extract_from_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::GlideAlarmDissemList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::GlideAlarmDissemList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::CharList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::TravelTimeList* v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::GlideAlarmList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structDisseIncident*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structPartialIR_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structKPEFusedData& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IntList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::TravelTimeList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::BooleanList& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structincident*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::PartialIRList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structKPEFusedData* v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::DisseIncidentList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structPartialIR*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::StringList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structTEMIR*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structTEMIR& v) {
  return itransport::_marshal_in(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::IncidentList& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::AIDTrafficAlertList* v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GlideAlarmList_var& v) {
  return itransport::_marshal_in(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::GlideAlarmDissemList& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::FgVmsBitmap& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structincident_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::IncidentList& v) {
  return itransport::_marshal_in(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::structGlideAlarm& v) {
  itransport::_insert_into_any(a, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structTravelTime*& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::structTEMIR_var& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::AIDTrafficAlertList_ptr& v) {
  return itransport::_marshal_out(s, v);
}
inline VISistream& operator>>(VISistream& s, itransport::LongList_var& v) {
  return itransport::_marshal_out(s, v);
}
inline void operator<<=(::CORBA::Any& a, const itransport::FloatList& v) {
  itransport::_insert_into_any(a, v);
}
inline VISostream& operator<<(VISostream& s, const itransport::structAIDTrafficAlert* v) {
  return itransport::_marshal_in(s, v);
}

#include "vpost.h"
#endif // __itransportIDL_idl___client
