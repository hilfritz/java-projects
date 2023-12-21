#ifndef __VMS_EXCEPTION_H_
#define __VMS_EXCEPTION_H_

namespace vms
{
	class VmsException
	{
		public:
			VmsException(CString msg) : m_message(msg) {}
			~VmsException() {}

			CString getMessage() const { return m_message; }
		private:
			CString m_message;
	};
}
#endif  // __VMS_EXCEPTION_H_
