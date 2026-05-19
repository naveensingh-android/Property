    package com.app.property.ui.fragment.vendorFlow

    import android.content.Intent
    import android.os.Bundle
    import android.view.LayoutInflater
    import android.view.View
    import android.view.ViewGroup
    import androidx.fragment.app.Fragment
    import com.app.property.R
    import com.app.property.databinding.DeleteAccountBottomsheetBinding
    import com.app.property.databinding.FragmentVendorProfileBinding
    import com.app.property.databinding.LogoutBottomsheetBinding
    import com.app.property.ui.activities.AboutUsActivity
    import com.app.property.ui.activities.ContactUsActivity
    import com.app.property.ui.activities.PrivacyPolicyActivity
    import com.app.property.ui.activities.RatingReviewsActivity
    import com.app.property.ui.activities.TermsConditionActivity
    import com.app.property.ui.activities.buyerFlow.ChatWithAIActivity
    import com.app.property.ui.activities.vendorFlow.ManageSubscriptionVendorActivity
    import com.app.property.ui.activities.vendorFlow.VendorEditProfileActivity
    import com.app.property.ui.activities.basicAuth.ChangePasswordActivity
    import com.app.property.ui.activities.basicAuth.LandingScreenActivity
    import com.app.property.utils.setSafeOnClickListener
    import com.google.android.material.bottomsheet.BottomSheetDialog

    class VendorProfileFragment : Fragment() {

        private var _binding: FragmentVendorProfileBinding? = null
        private val binding get() = _binding!!

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View {
            _binding = FragmentVendorProfileBinding.inflate(inflater, container, false)
            return binding.root
        }

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            setupClicks()
        }

        private fun setupClicks() =with(binding) {

            askViaCL.setSafeOnClickListener {
                val intent = Intent(requireContext(), ChatWithAIActivity::class.java)
                startActivity(intent)
            }

            progressCV.setSafeOnClickListener {
                val intent = Intent(requireContext(), VendorEditProfileActivity::class.java)
                startActivity(intent)
            }

            reviewsCountTV.setSafeOnClickListener {
                val intent = Intent(requireContext(), RatingReviewsActivity::class.java)
                startActivity(intent)
            }

            editProfileTV.setSafeOnClickListener {
                val intent = Intent(requireContext(), VendorEditProfileActivity::class.java)
                startActivity(intent)
            }


            deleteAccountCL.setOnClickListener {
                showDeleteAccountBottomSheet()
            }

            logoutCL.setOnClickListener {
                showLogoutBottomSheet()
            }

            manageSubscriptionCL.setOnClickListener {
                val intent = Intent(requireContext() , ManageSubscriptionVendorActivity::class.java)
                startActivity(intent)
            }

            changePasswordCL.setOnClickListener {
                val intent = Intent(requireContext(), ChangePasswordActivity::class.java)
                startActivity(intent)
            }

            contactUsCL.setOnClickListener {
                val intent = Intent(requireContext() , ContactUsActivity::class.java)
                startActivity(intent)
            }

            aboutUsCL.setOnClickListener {
                val intent = Intent(requireContext() , AboutUsActivity::class.java)
                startActivity(intent)
            }
            termsConditionCL.setOnClickListener {
                val intent = Intent(requireContext() , TermsConditionActivity::class.java)
                startActivity(intent)
            }
            privacyPolicyCL.setOnClickListener {
                val intent = Intent(requireContext() , PrivacyPolicyActivity::class.java)
                startActivity(intent)
            }

        }


        private fun showDeleteAccountBottomSheet() {

            val bottomBinding =
                DeleteAccountBottomsheetBinding.inflate(LayoutInflater.from(requireContext()))

            val dialog = BottomSheetDialog(requireContext(), R.style.BottomSheetDialogTheme)
            dialog.setContentView(bottomBinding.root)

            bottomBinding.deleteAccountTV.setOnClickListener {

                val intent = Intent(requireContext(), LandingScreenActivity::class.java)
                startActivity(intent)

                dialog.dismiss()
            }

            bottomBinding.cancelTV.setOnClickListener {
                dialog.dismiss()
            }

            dialog.show()
        }

        private fun showLogoutBottomSheet() {

            val bottomBinding =
                LogoutBottomsheetBinding.inflate(LayoutInflater.from(requireContext()))

            val dialog = BottomSheetDialog(requireContext(), R.style.BottomSheetDialogTheme)
            dialog.setContentView(bottomBinding.root)

            bottomBinding.logoutTV.setOnClickListener {

                val intent = Intent(requireContext(), LandingScreenActivity::class.java)
                startActivity(intent)

                dialog.dismiss()
            }

            bottomBinding.cancelTV.setOnClickListener {
                dialog.dismiss()
            }

            dialog.show()
        }

        override fun onDestroyView() {
            super.onDestroyView()
            _binding = null
        }
    }